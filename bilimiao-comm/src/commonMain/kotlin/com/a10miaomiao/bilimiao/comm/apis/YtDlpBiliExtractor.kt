package com.a10miaomiao.bilimiao.comm.apis

import com.a10miaomiao.bilimiao.comm.BilimiaoCommCore
import com.a10miaomiao.bilimiao.comm.miao.MiaoJson
import com.a10miaomiao.bilimiao.comm.network.ApiHelper
import com.a10miaomiao.bilimiao.comm.platform.PlatformProviders
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.Serializable
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException
import java.net.URLEncoder
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * yt-dlp style Bilibili video & bangumi stream extractor.
 *
 * Uses Bilibili's WBI-signed web playurl endpoint (`x/player/wbi/playurl`) with `try_look=1`
 * and clean browser headers (without mobile `app-key: android_hd` or `BiliDroid` User-Agent),
 * enabling 1080P (qn=80) and 720P (qn=64) DASH/MP4 video streaming even without login.
 */
object YtDlpBiliExtractor {

    const val YTDLP_USER_AGENT =
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36"

    private val httpClient = OkHttpClient()

    private val MIXIN_KEY_ENC_TAB = intArrayOf(
        46, 47, 18, 2, 53, 8, 23, 32, 15, 50, 10, 31, 58, 3, 45, 35,
        27, 43, 5, 49, 33, 9, 42, 19, 29, 28, 14, 39, 12, 38, 41, 13,
        37, 48, 7, 16, 24, 55, 40, 61, 26, 17, 0, 1, 60, 51, 30, 4,
        22, 25, 54, 21, 56, 59, 6, 63, 57, 62, 11, 36, 20, 34, 44, 52
    )

    private const val FALLBACK_IMG_KEY = "7cd084941338484aae1ad9425b84077c"
    private const val FALLBACK_SUB_KEY = "4932caff0ff746eab6f01bf08b70ac45"
    private const val WBI_CACHE_TTL_MS = 3600_000L

    private val wbiMutex = Mutex()
    @Volatile
    private var cachedMixinKey: String? = null
    @Volatile
    private var cachedAtMs: Long = 0L

    @Serializable
    private data class NavWbiImg(
        val img_url: String = "",
        val sub_url: String = "",
    )

    @Serializable
    private data class NavData(
        val wbi_img: NavWbiImg? = null,
    )

    @Serializable
    private data class NavResponse(
        val code: Int = 0,
        val data: NavData? = null,
    )

    @Serializable
    private data class WebPlayurlResponse(
        val code: Int = -1,
        val message: String = "",
        val data: PlayerAPI.PlayurlData? = null,
        val result: PlayerAPI.PlayurlData? = null,
    ) {
        val playurlData: PlayerAPI.PlayurlData?
            get() = data ?: result
    }

    fun videoHeaders(avid: String): Map<String, String> = mapOf(
        "Referer" to "https://www.bilibili.com/video/av$avid/",
        "Origin" to "https://www.bilibili.com",
        "User-Agent" to YTDLP_USER_AGENT,
    )

    fun bangumiHeaders(epid: String): Map<String, String> = mapOf(
        "Referer" to "https://www.bilibili.com/bangumi/play/ep$epid",
        "Origin" to "https://www.bilibili.com",
        "User-Agent" to YTDLP_USER_AGENT,
    )

    /**
     * Executes a clean browser-like GET request without attaching mobile `app-key: android_hd`
     * or `BiliDroid` User-Agent headers that cause Bilibili to restrict unauthenticated streams to 480p.
     */
    private suspend fun executeWebGet(
        url: String,
        headers: Map<String, String>,
    ): String = suspendCancellableCoroutine { cont ->
        val reqBuilder = Request.Builder().url(url).get()
        for ((k, v) in headers) {
            reqBuilder.header(k, v)
        }
        // Attach browser cookie (including buvid3 so WBI playurl treats session as a valid browser)
        val rawCookie = try {
            PlatformProviders.cookieProvider.getCookie(url)
        } catch (_: Exception) {
            ""
        }
        val buvid = try {
            BilimiaoCommCore.instance.getBilibiliBuvid()
        } catch (_: Exception) {
            ""
        }
        val cookieParts = mutableListOf<String>()
        if (rawCookie.isNotBlank()) {
            cookieParts.add(rawCookie.trim().trimEnd(';'))
        }
        if (buvid.isNotBlank() && "buvid3=" !in rawCookie) {
            cookieParts.add("buvid3=${buvid}infoc")
        }
        if ("CURRENT_QUALITY=" !in rawCookie) {
            cookieParts.add("CURRENT_QUALITY=80")
        }
        if ("CURRENT_FNVAL=" !in rawCookie) {
            cookieParts.add("CURRENT_FNVAL=4048")
        }
        if (cookieParts.isNotEmpty()) {
            reqBuilder.header("Cookie", cookieParts.joinToString("; "))
        }

        val call = httpClient.newCall(reqBuilder.build())
        cont.invokeOnCancellation { call.cancel() }
        call.enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                if (cont.isActive) cont.resumeWithException(e)
            }

            override fun onResponse(call: Call, response: Response) {
                try {
                    val bodyStr = response.body?.string() ?: ""
                    if (cont.isActive) cont.resume(bodyStr)
                } catch (e: Exception) {
                    if (cont.isActive) cont.resumeWithException(e)
                } finally {
                    response.close()
                }
            }
        })
    }

    private fun computeMixinKey(imgKey: String, subKey: String): String {
        val raw = imgKey + subKey
        if (raw.length < 64) return ""
        return buildString(32) {
            for (i in 0 until 32) {
                append(raw[MIXIN_KEY_ENC_TAB[i]])
            }
        }
    }

    private fun extractKeyFromUrl(url: String): String {
        val fileName = url.substringAfterLast('/')
        return fileName.substringBefore('.').trim()
    }

    private suspend fun getMixinKey(): String {
        val now = System.currentTimeMillis()
        cachedMixinKey?.let { key ->
            if (now - cachedAtMs < WBI_CACHE_TTL_MS && key.length == 32) {
                return key
            }
        }
        return wbiMutex.withLock {
            val nowLocked = System.currentTimeMillis()
            cachedMixinKey?.let { key ->
                if (nowLocked - cachedAtMs < WBI_CACHE_TTL_MS && key.length == 32) {
                    return@withLock key
                }
            }
            val fetched = try {
                val jsonStr = executeWebGet(
                    url = "https://api.bilibili.com/x/web-interface/nav",
                    headers = mapOf(
                        "User-Agent" to YTDLP_USER_AGENT,
                        "Referer" to "https://www.bilibili.com/",
                    ),
                )
                val res = MiaoJson.fromJson<NavResponse>(jsonStr)
                val wbiImg = res.data?.wbi_img
                val imgKey = wbiImg?.img_url?.let(::extractKeyFromUrl).orEmpty()
                val subKey = wbiImg?.sub_url?.let(::extractKeyFromUrl).orEmpty()
                if (imgKey.isNotEmpty() && subKey.isNotEmpty()) {
                    computeMixinKey(imgKey, subKey)
                } else {
                    ""
                }
            } catch (_: Exception) {
                ""
            }
            val finalKey = if (fetched.length == 32) {
                fetched
            } else {
                computeMixinKey(FALLBACK_IMG_KEY, FALLBACK_SUB_KEY)
            }
            cachedMixinKey = finalKey
            cachedAtMs = System.currentTimeMillis()
            finalKey
        }
    }

    private fun urlEncodeComponent(value: String): String {
        return URLEncoder.encode(value, "UTF-8")
            .replace("+", "%20")
            .replace("*", "%2A")
            .replace("%7E", "~")
    }

    private suspend fun buildWbiSignedUrl(
        baseUrl: String,
        params: Map<String, String>,
    ): String {
        val mixinKey = getMixinKey()
        val wts = (System.currentTimeMillis() / 1000L).toString()
        val chrFilter = Regex("[!'()*]")
        val sortedParams = params.toMutableMap().apply {
            put("wts", wts)
        }.toSortedMap()

        val query = sortedParams.entries.joinToString("&") { (k, v) ->
            val cleanVal = v.replace(chrFilter, "")
            "${urlEncodeComponent(k)}=${urlEncodeComponent(cleanVal)}"
        }
        val wRid = ApiHelper.getMD5(query + mixinKey)
        return "$baseUrl?$query&w_rid=$wRid"
    }

    private fun buildPlainQueryUrl(
        baseUrl: String,
        params: Map<String, String>,
    ): String {
        val query = params.entries.joinToString("&") { (k, v) ->
            "${urlEncodeComponent(k)}=${urlEncodeComponent(v)}"
        }
        return "$baseUrl?$query"
    }

    private fun hasPlayableStreams(data: PlayerAPI.PlayurlData?): Boolean {
        if (data == null) return false
        val hasDash = data.dash?.video?.isNotEmpty() == true
        val hasDurl = data.durl?.isNotEmpty() == true
        return hasDash || hasDurl
    }

    /**
     * Extracts Bilibili video playurl using yt-dlp's WBI + try_look=1 strategy.
     * Supports 1080P (qn=80) and 720P (qn=64) streaming without requiring login.
     */
    suspend fun getVideoPlayUrl(
        avid: String,
        cid: String,
        quality: Int = 80,
        fnval: Int = 4048,
    ): PlayerAPI.PlayurlData {
        val targetQn = if (quality in listOf(16, 32, 64, 74, 80, 112, 116, 120, 125, 126, 127)) {
            quality
        } else {
            80
        }
        val baseParams = linkedMapOf(
            "avid" to avid,
            "cid" to cid,
            "qn" to targetQn.toString(),
            "fnval" to fnval.toString(),
            "fnver" to "0",
            "fourk" to "1",
            "force_host" to "2",
            "try_look" to "1",
            "gaia_source" to "pre-load",
            "web_location" to "1550101",
            "otype" to "json",
        )
        val reqHeaders = videoHeaders(avid)

        // 1. Primary yt-dlp route: WBI-signed x/player/wbi/playurl with try_look=1
        try {
            val wbiUrl = buildWbiSignedUrl("https://api.bilibili.com/x/player/wbi/playurl", baseParams)
            val jsonStr = executeWebGet(wbiUrl, reqHeaders)
            val res = MiaoJson.fromJson<WebPlayurlResponse>(jsonStr)
            if (res.code == 0 && hasPlayableStreams(res.playurlData)) {
                return res.playurlData!!
            }
        } catch (_: Exception) {
        }

        // 2. Secondary fallback: Web x/player/playurl with try_look=1 (no mobile appkey)
        try {
            val webUrl = buildPlainQueryUrl("https://api.bilibili.com/x/player/playurl", baseParams)
            val jsonStr = executeWebGet(webUrl, reqHeaders)
            val res = MiaoJson.fromJson<WebPlayurlResponse>(jsonStr)
            if (res.code == 0 && hasPlayableStreams(res.playurlData)) {
                return res.playurlData!!
            }
        } catch (_: Exception) {
        }

        // 3. Tertiary fallback: HTML5 high_quality=1 MP4 stream
        val html5Params = linkedMapOf(
            "avid" to avid,
            "cid" to cid,
            "qn" to targetQn.toString(),
            "fnval" to "1",
            "fnver" to "0",
            "fourk" to "1",
            "high_quality" to "1",
            "platform" to "html5",
            "try_look" to "1",
            "otype" to "json",
        )
        val html5Url = buildPlainQueryUrl("https://api.bilibili.com/x/player/playurl", html5Params)
        val jsonStr = executeWebGet(html5Url, reqHeaders)
        val res = MiaoJson.fromJson<WebPlayurlResponse>(jsonStr)
        if (res.code == 0 && hasPlayableStreams(res.playurlData)) {
            return res.playurlData!!
        } else {
            throw Exception(res.message.ifBlank { "Failed to extract video stream (code ${res.code})" })
        }
    }

    /**
     * Extracts Bangumi/Anime playurl using yt-dlp's web PGC endpoint with try_look=1.
     */
    suspend fun getBangumiPlayUrl(
        epid: String,
        cid: String,
        quality: Int = 80,
        fnval: Int = 4048,
    ): PlayerAPI.PlayurlData {
        val targetQn = if (quality > 0) quality else 80
        val params = linkedMapOf(
            "ep_id" to epid,
            "cid" to cid,
            "qn" to targetQn.toString(),
            "fnval" to fnval.toString(),
            "fnver" to "0",
            "fourk" to "1",
            "force_host" to "2",
            "try_look" to "1",
            "otype" to "json",
        )
        val webUrl = buildPlainQueryUrl("https://api.bilibili.com/pgc/player/web/playurl", params)
        val jsonStr = executeWebGet(webUrl, bangumiHeaders(epid))
        val res = MiaoJson.fromJson<WebPlayurlResponse>(jsonStr)
        if (res.code == 0 && hasPlayableStreams(res.playurlData)) {
            return res.playurlData!!
        } else {
            throw Exception(res.message.ifBlank { "Failed to extract bangumi stream (code ${res.code})" })
        }
    }

    fun qualityLabel(qn: Int): String = when (qn) {
        127 -> "8K Ultra HD"
        126 -> "Dolby Vision"
        125 -> "HDR"
        120 -> "4K Ultra HD"
        116 -> "1080P 60fps"
        112 -> "1080P+ HD"
        80 -> "1080P HD"
        74 -> "720P 60fps"
        64 -> "720P HD"
        32 -> "480P"
        16 -> "360P"
        else -> "${qn}P"
    }
}
