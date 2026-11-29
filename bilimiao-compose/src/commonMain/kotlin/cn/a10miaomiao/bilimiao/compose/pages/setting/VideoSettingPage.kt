package cn.a10miaomiao.bilimiao.compose.pages.setting

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import cn.a10miaomiao.bilimiao.compose.base.ComposePage
import cn.a10miaomiao.bilimiao.compose.common.diViewModel
import cn.a10miaomiao.bilimiao.compose.common.localContentInsets
import cn.a10miaomiao.bilimiao.compose.common.mypage.PageConfig
import cn.a10miaomiao.bilimiao.compose.common.navigation.PageNavigator
import cn.a10miaomiao.bilimiao.compose.common.platform.Platform
import cn.a10miaomiao.bilimiao.compose.common.platform.platformInfo
import cn.a10miaomiao.bilimiao.compose.common.preference.rememberPreferenceFlow
import cn.a10miaomiao.bilimiao.compose.components.player.SubtitleStyleSpec
import cn.a10miaomiao.bilimiao.compose.components.player.bottomMarginDescription
import cn.a10miaomiao.bilimiao.compose.components.player.fontSizeDescription
import cn.a10miaomiao.bilimiao.compose.components.player.videoplayer.progress.desktopFullscreenModeLabel
import cn.a10miaomiao.bilimiao.compose.components.player.videoplayer.progress.desktopFullscreenModeOrder
import cn.a10miaomiao.bilimiao.compose.components.player.videoplayer.progress.fullscreenModeLabel
import cn.a10miaomiao.bilimiao.compose.components.player.videoplayer.progress.fullscreenModeMenuOrder
import cn.a10miaomiao.bilimiao.compose.components.preference.customSetsPreference
import cn.a10miaomiao.bilimiao.compose.components.preference.multiSelectIntPreference
import com.a10miaomiao.bilimiao.comm.datastore.SettingConstants
import com.a10miaomiao.bilimiao.comm.datastore.SettingPreferences
import com.a10miaomiao.bilimiao.comm.datastore.appDataStore
import com.a10miaomiao.bilimiao.comm.delegate.player.DesktopFullscreenMode
import com.a10miaomiao.bilimiao.comm.delegate.player.FullscreenMode
import com.a10miaomiao.bilimiao.comm.store.PlayerStore
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import cn.a10miaomiao.bilimiao.compose.common.preference.ProvidePreferenceLocals
import cn.a10miaomiao.bilimiao.compose.common.preference.listPreference
import cn.a10miaomiao.bilimiao.compose.common.preference.preference
import cn.a10miaomiao.bilimiao.compose.common.preference.preferenceCategory
import cn.a10miaomiao.bilimiao.compose.common.preference.switchPreference
import org.kodein.di.compose.rememberInstance
import org.kodein.di.DI
import org.kodein.di.DIAware
import org.kodein.di.instance

@Serializable
class VideoSettingPage : ComposePage {

    @Composable
    override fun Content() {
        val viewModel: VideoSettingPageViewModel = diViewModel { VideoSettingPageViewModel(it) }
        VideoSettingPageContent(viewModel)
    }
}

private class VideoSettingPageViewModel(
    override val di: DI,
) : ViewModel(), DIAware {

    private val pageNavigation by instance<PageNavigator>()

    private val playerEngineSelection = mapOf(
        SettingConstants.PLAYER_ENGINE_YTDLP to AnnotatedString("yt-dlp Player (1080p / 720p Streaming)"),
        SettingConstants.PLAYER_ENGINE_DEFAULT to AnnotatedString("Default Bilibili Player (App gRPC)"),
    )

    fun playerEngineSelectionName(value: Int) =
        playerEngineSelection[value] ?: AnnotatedString(value.toString())

    val playerEngineSelectionList = playerEngineSelection.keys.toList()

    private val fnvalSelection = mapOf(
        SettingConstants.PLAYER_FNVAL_DASH to AnnotatedString("DASH (4K supported)"),
        SettingConstants.PLAYER_FNVAL_MP4 to AnnotatedString("MP4 (up to 1080p)"),
    )

    fun fnvalSelectionName(value: Int) = fnvalSelection[value] ?: AnnotatedString(value.toString())
    val fnvalSelectionList = fnvalSelection.keys.toList()

    // 视频解码器（编码流）选择：默认强制 AVC 以避免老旧设备播放 HEVC/AV1 绿屏
    private val decoderSelection = mapOf(
        SettingConstants.PLAYER_DECODER_AUTO to AnnotatedString("Auto"),
        SettingConstants.PLAYER_DECODER_AVC to AnnotatedString("AVC (H.264)"),
        SettingConstants.PLAYER_DECODER_HEVC to AnnotatedString("HEVC (H.265)"),
        SettingConstants.PLAYER_DECODER_AV1 to AnnotatedString("AV1"),
    )

    fun decoderSelectionName(value: Int) =
        decoderSelection[value] ?: AnnotatedString(value.toString())

    val decoderSelectionList = decoderSelection.keys.toList()

    private val smartSourceSelection = mapOf(
        SettingConstants.PLAYER_SMART_SOURCE_OFF to AnnotatedString("Off"),
        SettingConstants.PLAYER_SMART_SOURCE_BACKGROUND to AnnotatedString("On"),
        // 「起播前测速」暂不放出入口：它会让每次起播最多多等 2.5 秒，先用后台测速把线路分数攒起来。
        // 仅隐藏了这里的选项，常量与 SmartSourceSelector 里的逻辑都还在，需要时放开这一行即可。
        // SettingConstants.PLAYER_SMART_SOURCE_BEFORE_PLAY to AnnotatedString("起播前测速（本次播放要多等一会儿）"),
    )

    fun smartSourceSelectionName(value: Int) =
        smartSourceSelection[value] ?: AnnotatedString(value.toString())

    val smartSourceSelectionList = smartSourceSelection.keys.toList()


    // 文案与顺序与播放器长按/右键全屏按钮弹出的方向菜单共用一份定义
    private val fullModeSelection = fullscreenModeMenuOrder.associate {
        it.value to AnnotatedString(fullscreenModeLabel(it))
    }

    // 未知值按运行时的解释回落（FullscreenMode.fromValue 兜底 AUTO），避免把裸数字显示给用户
    fun fullModeSelectionName(value: Int) =
        AnnotatedString(fullscreenModeLabel(FullscreenMode.fromValue(value)))

    val fullModeSelectionList = fullModeSelection.keys.toList()

    // 桌面端全屏方式：铺满屏幕 / 铺满窗口（与方向共用 PlayerFullMode 键，取值域不重叠）
    private val desktopFullModeSelection = desktopFullscreenModeOrder.associate {
        it.value to AnnotatedString(desktopFullscreenModeLabel(it))
    }

    fun desktopFullModeSelectionName(value: Int) =
        AnnotatedString(desktopFullscreenModeLabel(DesktopFullscreenMode.fromValue(value)))

    val desktopFullModeSelectionList = desktopFullModeSelection.keys.toList()


    private val openModeSelection = mapOf(
        SettingConstants.PLAYER_OPEN_MODE_AUTO_PLAY to AnnotatedString("Auto-play when no video is playing"),
        SettingConstants.PLAYER_OPEN_MODE_AUTO_REPLACE to AnnotatedString("Auto-replace when playing"),
        SettingConstants.PLAYER_OPEN_MODE_AUTO_REPLACE_PAUSE to AnnotatedString("Auto-replace when paused"),
        SettingConstants.PLAYER_OPEN_MODE_AUTO_REPLACE_COMPLETE to AnnotatedString("Auto-replace when playback finishes"),
        SettingConstants.PLAYER_OPEN_MODE_AUTO_CLOSE to AnnotatedString("Auto-close when leaving detail page"),
        SettingConstants.PLAYER_OPEN_MODE_AUTO_FULL_SCREEN to AnnotatedString("Auto-fullscreen in portrait mode"),
        SettingConstants.PLAYER_OPEN_MODE_AUTO_FULL_SCREEN_LANDSCAPE to AnnotatedString("Auto-fullscreen in landscape mode"),
    )

    fun openModeSelectionName(value: Int) =
        openModeSelection[value] ?: AnnotatedString(value.toString())

    val openModeSelectionList = openModeSelection.keys.toList()

    private val orderSelection = mapOf(
        SettingConstants.PLAYER_ORDER_LOOP to AnnotatedString("Loop playback (loops playlist if options below are checked, otherwise loops single video)"),
        SettingConstants.PLAYER_ORDER_NEXT_P to AnnotatedString("Auto-play next part"),
        SettingConstants.PLAYER_ORDER_NEXT_VIDEO to AnnotatedString("Auto-play next video"),
        SettingConstants.PLAYER_ORDER_NEXT_EPISODE to AnnotatedString("Auto-play next episode (Anime)"),
    )

    fun orderSelectionName(value: Int) = orderSelection[value] ?: AnnotatedString(value.toString())
    val orderSelectionList = orderSelection.keys.toList()

    private val bottomProgressBarShowSelection = mapOf(
        SettingConstants.PLAYER_BOTTOM_PROGRESS_BAR_SHOW_IN_SMALL
                to AnnotatedString("Show bottom progress bar in small player"),
        SettingConstants.PLAYER_BOTTOM_PROGRESS_BAR_SHOW_IN_FULL
                to AnnotatedString("Show bottom progress bar in fullscreen"),
        SettingConstants.PLAYER_BOTTOM_PROGRESS_BAR_SHOW_IN_PIP
                to AnnotatedString("Show bottom progress bar in PiP mode"),
    )

    fun bottomProgressBarShowName(value: Int) = bottomProgressBarShowSelection[value]
        ?: AnnotatedString(value.toString())

    val bottomProgressBarShowSelectionList = bottomProgressBarShowSelection.keys.toList()

    fun proxyClick() {
        pageNavigation.navigate(ProxySettingPage())
    }

    fun autoStopTimerClick() {
        pageNavigation.navigate(AutoStopTimerPage())
    }

    fun subtitleStyleClick() {
        pageNavigation.navigate(SubtitleStyleSettingPage())
    }

}


@Composable
private fun VideoSettingPageContent(
    viewModel: VideoSettingPageViewModel
) {
    PageConfig(
        title = "Playback Settings"
    )
    val windowInsets = localContentInsets()
    val playerStore: PlayerStore by rememberInstance()

    val dataStore = remember {
        appDataStore
    }

    ProvidePreferenceLocals(
        flow = rememberPreferenceFlow(dataStore)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = windowInsets.leftDp.dp,
                    end = windowInsets.rightDp.dp,
                )
        ) {
            item("top") {
                Spacer(
                    modifier = Modifier.height(windowInsets.topDp.dp)
                )
            }
            preferenceCategory(
                key = "player",
                title = {
                    Text("Player")
                }
            )
            listPreference(
                key = SettingPreferences.PlayerEngine.name,
                title = {
                    Text("Video player engine")
                },
                summary = {
                    Text("Switch between yt-dlp player (supports 1080p and 720p streaming without login) and Default Bilibili gRPC player")
                },
                defaultValue = SettingConstants.PLAYER_ENGINE_DEFAULT_VALUE,
                values = viewModel.playerEngineSelectionList,
                valueToText = viewModel::playerEngineSelectionName
            )
            switchPreference(
                key = SettingPreferences.PlayerBackground.name,
                title = {
                    Text("Background playback")
                },
                summary = {
                    Text("Keep playing even when you leave the app.")
                },
                defaultValue = true,
            )
            switchPreference(
                key = SettingPreferences.PlayerAudioFocus.name,
                title = {
                    Text("Audio focus")
                },
                summary = {
                    Text("Disable to allow simultaneous playback with other apps")
                },
                defaultValue = true,
            )
            listPreference(
                key = SettingPreferences.PlayerDecoder.name,
                title = {
                    Text("Video decoder")
                },
                summary = {
                    Text("Select preferred video codec; older devices may show green screen with HEVC/AV1, so AVC is forced by default")
                },
                defaultValue = SettingConstants.PLAYER_DECODER_DEFAULT,
                values = viewModel.decoderSelectionList,
                valueToText = viewModel::decoderSelectionName
            )

            preferenceCategory(
                key = "source",
                title = {
                    Text("Video Source")
                }
            )
            listPreference(
                key = SettingPreferences.PlayerFnval.name,
                title = {
                    Text("Video format")
                },
                summary = {
                    Text("Try switching formats if playback fails")
                },
                defaultValue = SettingConstants.PLAYER_FNVAL_DASH,
                values = viewModel.fnvalSelectionList,
                valueToText = viewModel::fnvalSelectionName
            )
            listPreference(
                key = SettingPreferences.PlayerSmartSourceMode.name,
                title = {
                    Text("Smart source selection")
                },
                summary = {
                    Text("Benchmark video CDN routes and prioritize the fastest one")
                },
                defaultValue = SettingConstants.PLAYER_SMART_SOURCE_DEFAULT,
                values = viewModel.smartSourceSelectionList,
                valueToText = viewModel::smartSourceSelectionName
            )
            preference(
                key = SettingPreferences.PlayerProxy.name,
                title = {
                    Text("Region restriction")
                },
                summary = {
                    Text("Proxy settings for region-locked content")
                },
                onClick = viewModel::proxyClick
            )

            preferenceCategory(
                key = "control",
                title = {
                    Text("Playback Controls")
                }
            )
            switchPreference(
                key = SettingPreferences.PlayerNotification.name,
                title = {
                    Text("Media notification controls")
                },
                summary = {
                    if (it) {
                        Text(text = "Shown only while playing")
                    } else {
                        Text(text = "Hidden from notification shade")
                    }
                },
                defaultValue = true,
            )
            multiSelectIntPreference(
                key = SettingPreferences.PlayerOpenMode.name,
                title = {
                    Text("Auto playback behavior")
                },
                summary = {
                    Text("Automatic actions when opening or leaving a video page")
                },
                values = viewModel.openModeSelectionList,
                defaultValue = SettingConstants.PLAYER_OPEN_MODE_DEFAULT,
                valueToText = viewModel::openModeSelectionName,
            )
            multiSelectIntPreference(
                key = SettingPreferences.PlayerOrder.name,
                title = {
                    Text("Playback order")
                },
                summary = {
                    Text("Multiple options can be combined")
                },
                defaultValue = SettingConstants.PLAYER_ORDER_DEFAULT,
                values = viewModel.orderSelectionList,
                valueToText = viewModel::orderSelectionName
            )
            switchPreference(
                key = SettingPreferences.PlayerOrderRandom.name,
                title = {
                    Text("Shuffle playback")
                },
                summary = {
                    Text("Play a random next video when finished (ignored when looping a single video)")
                },
                defaultValue = false,
            )
            // 全屏形态：桌面端没有屏幕方向，只需在「窗口是否进入全屏」之间选择；
            // 两端共用 PlayerFullMode 键，只是取值域不同
            if (platformInfo.platform == Platform.DESKTOP) {
                listPreference(
                    key = SettingPreferences.PlayerFullMode.name,
                    title = {
                        Text("Fullscreen mode")
                    },
                    summary = {
                        Text("Fill screen: enters window fullscreen; Fill window: keeps window size. Also accessible by long-pressing or right-clicking the fullscreen button")
                    },
                    defaultValue = SettingConstants.PLAYER_DESKTOP_FULL_MODE_SCREEN,
                    values = viewModel.desktopFullModeSelectionList,
                    valueToText = viewModel::desktopFullModeSelectionName
                )
            } else {
                listPreference(
                    key = SettingPreferences.PlayerFullMode.name,
                    title = {
                        Text("Fullscreen orientation")
                    },
                    summary = {
                        Text("Also accessible by long-pressing the fullscreen button in the player")
                    },
                    defaultValue = SettingConstants.PLAYER_FULL_MODE_AUTO,
                    values = viewModel.fullModeSelectionList,
                    valueToText = viewModel::fullModeSelectionName
                )
            }
            multiSelectIntPreference(
                key = SettingPreferences.PlayerBottomProgressBarShow.name,
                title = {
                    Text("Bottom progress bar")
                },
                summary = { value ->
                    if (value != 0) {
                        Text("Visible along the bottom edge")
                    } else {
                        Text("Hidden")
                    }
                },
                defaultValue = 0,
                values = viewModel.bottomProgressBarShowSelectionList,
                valueToText = viewModel::bottomProgressBarShowName
            )
            customSetsPreference(
                key = SettingPreferences.PlayerSpeedValues.name,
                title = {
                    Text("Custom playback speeds")
                },
                defaultValue = SettingConstants.PLAYER_SPEED_SETS,
                valueText = {
                    Text(
                        text = it + "x",
                        modifier = Modifier.widthIn(min = 48.dp),
                        textAlign = TextAlign.Center,
                    )
                },
                valueCanEdit = {
                    it !in SettingConstants.PLAYER_SPEED_SETS
                },
                canAdd = {
                    it.size < 10
                }
            )
            preference(
                key = "auto_stop_duration",
                title = {
                    Text("Sleep timer")
                },
                summary = {
                    Text("Based on video playback duration rather than wall-clock time")
                },
                onClick = viewModel::autoStopTimerClick
            )

//            preferenceCategory(
//                key = "small",
//                title = {
//                    Text(text = "横屏状态小屏设置")
//                }
//            )
//            switchPreference(
//                key = SettingPreferences.PlayerSmallDraggable.name,
//                title = {
//                    Text(text = "小屏时整个播放器可拖拽")
//                },
//                summary = {
//                    if (it) {
//                        Text(text = "已启用，播放时可拖拽小屏播放器")
//                    } else {
//                        Text(text = "启用后，小屏状态时播放器手势无效")
//                    }
//                },
//                defaultValue = false,
//            )
//            sliderIntPreference(
//                key = SettingPreferences.PlayerSmallShowArea.name,
//                title = {
//                    Text(text = "小屏时播放面积")
//                },
//                valueRange = 150..600,
//                defaultValue = 480,
//                valueText = {
//                    Text(text = it.toString())
//                }
//            )
//            sliderIntPreference(
//                key = SettingPreferences.PlayerHoldShowArea.name,
//                title = {
//                    Text(text = "小屏挂起后播放面积")
//                },
//                valueRange = 100..300,
//                defaultValue = 130,
//                valueText = {
//                    Text(text = it.toString())
//                }
//            )

            preferenceCategory(
                key = "subtitle",
                title = {
                    Text("Subtitles")
                }
            )
            switchPreference(
                key = SettingPreferences.PlayerSubtitleShow.name,
                title = {
                    Text("Show subtitles")
                },
                summary = {
                    if (it) {
                        Text("Subtitles enabled")
                    } else {
                        Text("Subtitles disabled")
                    }
                },
                defaultValue = true,
            )
            switchPreference(
                key = SettingPreferences.PlayerAiSubtitleShow.name,
                title = {
                    Text("Show AI subtitles")
                },
                summary = {
                    Text("Refers to AI subtitles generated by the Uploader; not available on all videos")
                },
                defaultValue = false,
            )
            // 字幕样式（字号 / 距底部距离 / 单位模式）集中到独立设置页，带预览与尺寸标注
            preference(
                key = "subtitle_style",
                title = {
                    Text("Subtitle style")
                },
                summary = {
                    // 摘要取真实当前值：与字幕样式页预览读的是同一份数据
                    val subtitleSpec = remember(dataStore) {
                        dataStore.data.map { readSubtitleStyleSpec(it) }
                    }.collectAsState(initial = SubtitleStyleSpec.Default).value
                    Text(
                        "${subtitleSpec.fontSizeDescription()} · " +
                                "Bottom margin ${subtitleSpec.bottomMarginDescription()}"
                    )
                },
                onClick = viewModel::subtitleStyleClick
            )

            item("bottom") {
                Spacer(
                    modifier = Modifier.height(
                        windowInsets.bottom
                    )
                )
            }
        }
    }
}