package cn.a10miaomiao.bilimiao.download.entry

import kotlin.math.floor

data class CurrentDownloadInfo(
    val taskId: Long,
    val parentDirPath: String,
    val parentId: String,
    val id: Long,
    val name: String,
    val url: String,
    var length: Long = 0,
    var size: Long = 0,
    var progress: Long = 0L,
    var status: Int = STATUS_WAIT,
    var header: Map<String, String> = mapOf()
) {
    val statusText get() = when (status) {
        STATUS_FAIL_DOWNLOAD -> "Download failed"
        STATUS_FAIL_DANMAKU -> "Failed to fetch danmaku"
        STATUS_FAIL_PLAYURL -> "Failed to fetch stream URL"
        STATUS_DOWNLOADING -> {
            val percent = if (size > 0) progress * 100.0 / size else 0.0
            "Downloading ${percent.format(2)}%"
        }
        STATUS_AUDIO_DOWNLOADING -> {
            "Downloading audio"
        }
        STATUS_COMPLETED -> "Download complete"
        STATUS_PAUSE -> "Paused"
        STATUS_GET_DANMAKU -> "Fetching danmaku"
        STATUS_GET_PLAYURL -> "Fetching stream URL"
        STATUS_WAIT -> "Waiting"
        else -> "Waiting"
    }

    val rate get() = if (size == 0L) 0F else progress.toFloat() / size.toFloat()

    companion object {
        const val STATUS_DOWNLOADING = 100
        const val STATUS_AUDIO_DOWNLOADING = 101
        const val STATUS_COMPLETED = 200
        const val STATUS_PAUSE = 201
        const val STATUS_GET_DANMAKU = 102
        // 注意：曾与 STATUS_AUDIO_DOWNLOADING(101) 撞值，导致 statusText 永远显示「正在下载音频」，
        // 「获取播放地址」分支不可达；这里单独分配一个值
        const val STATUS_GET_PLAYURL = 103
        const val STATUS_FAIL_DOWNLOAD = -100
        const val STATUS_FAIL_DANMAKU = -102
        const val STATUS_FAIL_PLAYURL = -101
        const val STATUS_WAIT = 0
    }

}

private fun Double.format(decimals: Int): String {
    val factor = buildString { append("1"); repeat(decimals) { append("0") } }.toDouble()
    val rounded = floor(this * factor + 0.5) / factor
    val str = rounded.toString()
    val dotIndex = str.indexOf('.')
    return if (dotIndex < 0) {
        str + "." + "0".repeat(decimals)
    } else {
        val decimalsPresent = str.length - dotIndex - 1
        if (decimalsPresent >= decimals) str.substring(0, dotIndex + decimals + 1)
        else str + "0".repeat(decimals - decimalsPresent)
    }
}