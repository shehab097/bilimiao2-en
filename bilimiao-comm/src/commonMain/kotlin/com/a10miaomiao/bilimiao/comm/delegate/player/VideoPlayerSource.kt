package com.a10miaomiao.bilimiao.comm.delegate.player

import bilibili.app.playurl.v1.CodeType
import bilibili.app.playurl.v1.PlayURLGRPC
import bilibili.app.playurl.v1.PlayViewReq
import bilibili.app.playurl.v1.Stream
import bilibili.community.service.dm.v1.DMGRPC
import bilibili.community.service.dm.v1.DmViewReq
import com.a10miaomiao.bilimiao.comm.apis.PlayerAPI
import com.a10miaomiao.bilimiao.comm.apis.YtDlpBiliExtractor
import com.a10miaomiao.bilimiao.comm.datastore.SettingConstants
import com.a10miaomiao.bilimiao.comm.delegate.player.entity.DashSource
import com.a10miaomiao.bilimiao.comm.delegate.player.entity.PlayerSourceIds
import com.a10miaomiao.bilimiao.comm.delegate.player.entity.PlayerSourceInfo
import com.a10miaomiao.bilimiao.comm.delegate.player.entity.SubtitleSourceInfo
import com.a10miaomiao.bilimiao.comm.delegate.player.entity.selectDashVideo
import com.a10miaomiao.bilimiao.comm.delegate.player.source.SourceUrlSet
import com.a10miaomiao.bilimiao.comm.network.ApiHelper
import com.a10miaomiao.bilimiao.comm.network.BiliApiService
import com.a10miaomiao.bilimiao.comm.network.BiliGRPCHttp
import com.a10miaomiao.bilimiao.comm.network.MiaoHttp
import com.a10miaomiao.bilimiao.comm.utils.UrlUtil
import com.a10miaomiao.bilimiao.comm.utils.miaoLogger

open class VideoPlayerSource(
    override val mainTitle: String,
    override val title: String,
    override val coverUrl: String,
    var aid: String,
    override var id: String,
    override val ownerId: String,
    override val ownerName: String,
): BasePlayerSource() {

    var pages = emptyList<PageInfo>()

    override suspend fun getPlayerUrl(quality: Int, fnval: Int): PlayerSourceInfo {
        val codecId = SettingConstants.playerDecoderToCodecId(decoder)
        if (playerEngine == SettingConstants.PLAYER_ENGINE_YTDLP) {
            getYtDlpPlayerUrl(quality, fnval, codecId)?.let {
                return it
            }
        }
        getGrpcPlayerUrl(quality, fnval, codecId)?.let {
            return it
        }
        val res = BiliApiService.playerAPI
            .getVideoPalyUrl(aid, id, quality, fnval)

        return buildPlayurlSourceInfo(
            res = res,
            requestedQuality = quality,
            codecId = codecId,
            headers = mapOf(
                "Referer" to BiliApiService.playerAPI.DEFAULT_REFERER,
                "User-Agent" to BiliApiService.playerAPI.DEFAULT_USER_AGENT,
            ),
        )
    }

    private suspend fun getYtDlpPlayerUrl(
        quality: Int,
        fnval: Int,
        codecId: Int?,
    ): PlayerSourceInfo? {
        return try {
            val targetQn = if (quality < 64 && quality != 32 && quality != 16) 80 else quality
            val res = YtDlpBiliExtractor.getVideoPlayUrl(
                avid = aid,
                cid = id,
                quality = targetQn,
                fnval = fnval,
            )
            buildPlayurlSourceInfo(
                res = res,
                requestedQuality = targetQn,
                codecId = codecId,
                headers = YtDlpBiliExtractor.videoHeaders(aid),
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private suspend fun buildPlayurlSourceInfo(
        res: PlayerAPI.PlayurlData,
        requestedQuality: Int,
        codecId: Int?,
        headers: Map<String, String>,
    ): PlayerSourceInfo {
        return defaultPlayerSource.also {
            it.lastPlayCid = res.last_play_cid ?: ""
            it.lastPlayTime = res.last_play_time ?: 0
            val dash = res.dash
            it.header = headers
            if (dash != null && dash.video.isNotEmpty()) {
                it.duration = dash.duration * 1000L
                val availableQualities = dash.video.map { v -> v.id }.distinct().sortedDescending()
                val descriptionMap = res.accept_quality.mapIndexed { index, q ->
                    q to (res.accept_description.getOrNull(index) ?: YtDlpBiliExtractor.qualityLabel(q))
                }.toMap()
                it.acceptList = if (availableQualities.isNotEmpty()) {
                    availableQualities.map { q ->
                        PlayerSourceInfo.AcceptInfo(q, descriptionMap[q] ?: YtDlpBiliExtractor.qualityLabel(q))
                    }
                } else {
                    res.accept_quality.mapIndexed { index, q ->
                        PlayerSourceInfo.AcceptInfo(
                            q,
                            res.accept_description.getOrNull(index) ?: YtDlpBiliExtractor.qualityLabel(q)
                        )
                    }
                }
                val targetQuality = when {
                    requestedQuality in availableQualities -> requestedQuality
                    res.quality in availableQualities -> res.quality
                    else -> availableQualities.firstOrNull { q -> q <= requestedQuality }
                        ?: availableQualities.firstOrNull()
                        ?: res.quality
                }
                val dashVideo = selectDashVideo(dash.video, targetQuality, codecId)
                    ?: throw Exception("No playable DASH video found")
                it.quality = dashVideo.id
                it.height = dashVideo.height
                it.width = dashVideo.width
                val audioDash = dash.audio?.maxByOrNull { a -> a.bandwidth } ?: dash.audio?.firstOrNull()
                val resolved = resolveSourceUrls(
                    video = SourceUrlSet(dashVideo.base_url, dashVideo.backup_url ?: emptyList()),
                    audio = audioDash?.let { a -> SourceUrlSet(a.base_url, a.backup_url ?: emptyList()) },
                    headers = it.header,
                )
                it.url = if (resolved.audioUrl == null) {
                    resolved.videoUrl
                } else {
                    "[merging]\n${resolved.videoUrl}\n${resolved.audioUrl}"
                }
            } else {
                it.quality = res.quality
                it.acceptList = res.accept_quality.mapIndexed { index, i ->
                    PlayerSourceInfo.AcceptInfo(
                        i,
                        res.accept_description.getOrNull(index) ?: YtDlpBiliExtractor.qualityLabel(i)
                    )
                }
                val durl = res.durl?.takeIf { list -> list.isNotEmpty() }
                    ?: throw Exception("No playable video stream found")
                if (durl.size == 1) {
                    it.duration = durl[0].length
                    it.url = if (uposHost.isNotBlank()) {
                        UrlUtil.replaceHost(durl[0].url, uposHost)
                    } else {
                        durl[0].url
                    }
                } else {
                    var duration = 0L
                    it.url = "[concatenating]\n" + durl.joinToString("\n") { d ->
                        duration += d.length
                        if (uposHost.isNotBlank()) {
                            UrlUtil.replaceHost(d.url, uposHost)
                        } else {
                            d.url
                        }
                    }
                    it.duration = duration
                }
            }
        }
    }

    private suspend fun getGrpcPlayerUrl(quality: Int, fnval: Int, codecId: Int?): PlayerSourceInfo? {
        val result = BiliGRPCHttp.request {
            val req = PlayViewReq(
                aid = aid.toLong(),
                cid = id.toLong(),
                qn = quality.toLong(),
                download = 0,
                fnval = fnval,
                fnver = 0,
                forceHost = 2,
                fourk = true,
                preferCodecType = when (codecId) {
                    7 -> CodeType.CODE264
                    12 -> CodeType.CODE265
                    13 -> CodeType.CODEAV1
                    else -> CodeType.NOCODE
                },
            )
            PlayURLGRPC.playView(req)
        }.awaitCall()
        val videoInfo = result.videoInfo ?: return null
        val playerSource = defaultPlayerSource
        val availableStreamList = videoInfo.streamList.filter {
            it.content != null
        }
        playerSource.header = mapOf(
            "User-Agent" to "Mozilla/5.0 BiliDroid/1.41.0 (bbcallen@gmail.com)",
        )
        if (availableStreamList.isEmpty()) {
            return null
        }
        playerSource.acceptList = availableStreamList.map {
            val acceptInfo = it.streamInfo!!
            PlayerSourceInfo.AcceptInfo(
                acceptInfo.quality,
                acceptInfo.newDescription
            )
        }
        // 强制编码时优先只保留对应 codecid 的 DASH 流；服务端没给该编码就退回全部，
        // 避免「选了 AVC 却实际播了 HEVC」在老旧设备上绿屏
        val codecStreamList = codecId?.let { cid ->
            availableStreamList.filter { stream ->
                val dashVideo = stream.content as? Stream.Content.DashVideo
                dashVideo == null || dashVideo.value.codecid == cid
            }.ifEmpty { availableStreamList }
        } ?: availableStreamList
        val stream = codecStreamList.firstOrNull {
            it.streamInfo?.quality == quality
        } ?: codecStreamList.firstOrNull()
        val streamContent = stream?.content ?: return null
        playerSource.quality = stream.streamInfo?.quality ?: videoInfo.quality
        playerSource.duration = videoInfo.timelength
        when (streamContent) {
            is Stream.Content.DashVideo -> {
                val dash = streamContent.value
                val dashAudio = videoInfo.dashAudio
                val audio = dashAudio.firstOrNull {
                    it.id == dash.audioId && it.baseUrl.isNotEmpty()
                } ?: dashAudio.firstOrNull { it.baseUrl.isNotEmpty() }
                playerSource.height = dash.height
                playerSource.width = dash.width
                val resolved = resolveSourceUrls(
                    video = SourceUrlSet(dash.baseUrl, dash.backupUrl),
                    audio = audio?.let { SourceUrlSet(it.baseUrl, it.backupUrl) },
                    headers = playerSource.header,
                )
                playerSource.url = if (resolved.audioUrl == null) {
                    resolved.videoUrl
                } else {
                    "[merging]\n${resolved.videoUrl}\n${resolved.audioUrl}"
                }
            }
            is Stream.Content.SegmentVideo -> {
                val durl = streamContent.value
                playerSource.url = "[concatenating]\n" + durl.segment.joinToString("\n") { it.url }
            }
        }
        miaoLogger().d(
            "获取播放器地址成功",
            "url" to playerSource.url,
            "header" to playerSource.header,)
        return playerSource
    }

    override fun getSourceIds(): PlayerSourceIds {
        return PlayerSourceIds(
            cid = id,
            aid = aid,
        )
    }

    override suspend fun getSubtitles(): List<SubtitleSourceInfo> {
        try {
            val req = DmViewReq(
                pid = aid.toLong(),
                oid = id.toLong(),
                type = 1,
                spmid = "main.ugc-video-detail.0.0"
            )
            val res = BiliGRPCHttp.request {
                DMGRPC.dmView(req)
            }.awaitCall()
            val subtitle = res.subtitle
            return if (subtitle == null) {
                listOf()
            } else {
                subtitle.subtitles.map {
                    SubtitleSourceInfo(
                        id = it.id.toString(),
                        lan = it.lan,
                        lan_doc = it.lanDoc,
                        subtitle_url = it.subtitleUrl,
                        ai_status = it.aiStatus.value,
                    )
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return emptyList()
    }

    override suspend fun historyReport(progress: Long) {
        try {
            val realtimeProgress = progress.toString()
            MiaoHttp.request {
                url = "https://api.bilibili.com/x/v2/history/report"
                formBody = ApiHelper.createParams(
                    "aid" to aid,
                    "cid" to id,
                    "progress" to realtimeProgress,
                    "realtime" to realtimeProgress,
                    "type" to "3"
                )
                method = MiaoHttp.POST
            }.awaitCall()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun next(): BasePlayerSource? {
        val index = pages.indexOfFirst { it.cid == id }
        val nextIndex = index + 1
        if (nextIndex in pages.indices) {
            val nextPage = pages[nextIndex]
            val nextPlayerSource = VideoPlayerSource(
                mainTitle = mainTitle,
                title = nextPage.title,
                coverUrl = coverUrl,
                aid = aid,
                id = nextPage.cid,
                ownerId = ownerId,
                ownerName = ownerName,
            )
            nextPlayerSource.pages = pages
            return nextPlayerSource
        }
        return null
    }

    data class PageInfo(
        val cid: String,
        val title: String,
    )

}

expect fun createVideoPlayerSource(
    mainTitle: String,
    title: String,
    coverUrl: String,
    aid: String,
    id: String,
    ownerId: String,
    ownerName: String,
): VideoPlayerSource
