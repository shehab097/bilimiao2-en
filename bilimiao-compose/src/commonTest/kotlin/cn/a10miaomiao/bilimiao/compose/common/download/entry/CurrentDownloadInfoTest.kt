package cn.a10miaomiao.bilimiao.compose.common.download.entry

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * 下载状态值的纯逻辑测试.
 *
 * 覆盖曾经踩过的坑: [CurrentDownloadInfo.STATUS_GET_PLAYURL] 与
 * [CurrentDownloadInfo.STATUS_AUDIO_DOWNLOADING] 撞值, 导致「获取播放地址」的提示
 * 永远显示成「正在下载音频」.
 */
class CurrentDownloadInfoTest {

    private fun info(
        status: Int,
        progress: Long = 0L,
        size: Long = 0L,
    ) = CurrentDownloadInfo(
        taskId = 1L,
        parentDirPath = "",
        parentId = "",
        id = 2L,
        name = "",
        url = "",
        length = 0L,
        size = size,
        progress = progress,
        status = status,
    )

    @Test
    fun statusValuesAreDistinct() {
        val values = listOf(
            CurrentDownloadInfo.STATUS_WAIT,
            CurrentDownloadInfo.STATUS_DOWNLOADING,
            CurrentDownloadInfo.STATUS_AUDIO_DOWNLOADING,
            CurrentDownloadInfo.STATUS_GET_DANMAKU,
            CurrentDownloadInfo.STATUS_GET_PLAYURL,
            CurrentDownloadInfo.STATUS_COMPLETED,
            CurrentDownloadInfo.STATUS_PAUSE,
            CurrentDownloadInfo.STATUS_FAIL_DOWNLOAD,
            CurrentDownloadInfo.STATUS_FAIL_DANMAKU,
            CurrentDownloadInfo.STATUS_FAIL_PLAYURL,
        )
        assertEquals(values.size, values.toSet().size, "Status values must be distinct: $values")
    }

    @Test
    fun getPlayUrlDoesNotShowAsDownloadingAudio() {
        assertEquals(
            "Fetching Play URL",
            info(CurrentDownloadInfo.STATUS_GET_PLAYURL).statusText,
        )
        assertEquals(
            "Downloading Audio",
            info(CurrentDownloadInfo.STATUS_AUDIO_DOWNLOADING).statusText,
        )
    }

    @Test
    fun statusTextMapping() {
        assertEquals("Waiting", info(CurrentDownloadInfo.STATUS_WAIT).statusText)
        assertEquals("Fetching Danmaku", info(CurrentDownloadInfo.STATUS_GET_DANMAKU).statusText)
        assertEquals("Download Complete", info(CurrentDownloadInfo.STATUS_COMPLETED).statusText)
        assertEquals("Paused", info(CurrentDownloadInfo.STATUS_PAUSE).statusText)
        assertEquals("Download Failed", info(CurrentDownloadInfo.STATUS_FAIL_DOWNLOAD).statusText)
        assertEquals("Failed to Fetch Danmaku", info(CurrentDownloadInfo.STATUS_FAIL_DANMAKU).statusText)
        assertEquals("Failed to Fetch Play URL", info(CurrentDownloadInfo.STATUS_FAIL_PLAYURL).statusText)
    }

    @Test
    fun downloadingTextShowsRoundedPercent() {
        assertEquals(
            "Downloading 50.00%",
            info(CurrentDownloadInfo.STATUS_DOWNLOADING, progress = 50L, size = 100L).statusText,
        )
        assertEquals(
            "Downloading 0.00%",
            info(CurrentDownloadInfo.STATUS_DOWNLOADING).statusText,
        )
        assertEquals(
            "Downloading 33.33%",
            info(CurrentDownloadInfo.STATUS_DOWNLOADING, progress = 1L, size = 3L).statusText,
        )
    }

    @Test
    fun rateIsZeroBeforeLengthKnown() {
        assertEquals(0F, info(CurrentDownloadInfo.STATUS_WAIT).rate)
        assertTrue(info(CurrentDownloadInfo.STATUS_DOWNLOADING, progress = 25L, size = 100L).rate == 0.25F)
    }
}
