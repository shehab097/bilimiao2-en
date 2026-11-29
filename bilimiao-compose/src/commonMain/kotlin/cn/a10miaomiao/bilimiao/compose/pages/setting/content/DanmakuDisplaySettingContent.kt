package cn.a10miaomiao.bilimiao.compose.pages.setting.content

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cn.a10miaomiao.bilimiao.compose.common.localContentInsets
import cn.a10miaomiao.bilimiao.compose.common.preference.rememberPreferenceFlow
import cn.a10miaomiao.bilimiao.compose.components.preference.sliderIntPreference
import com.a10miaomiao.bilimiao.comm.datastore.SettingPreferences
import com.a10miaomiao.bilimiao.comm.datastore.appDataStore
import kotlinx.coroutines.flow.map
import cn.a10miaomiao.bilimiao.compose.common.preference.ProvidePreferenceLocals
import cn.a10miaomiao.bilimiao.compose.common.preference.preferenceCategory
import cn.a10miaomiao.bilimiao.compose.common.preference.sliderPreference
import cn.a10miaomiao.bilimiao.compose.common.preference.switchPreference

@Composable
internal fun DanmakuDisplaySettingContent(
    danmakuPreferences: SettingPreferences.Danmaku,
) {
    val windowInsets = localContentInsets()

    val dataStore = remember {
        appDataStore
    }

    val enableSetting = if (danmakuPreferences.name != "default") {
        dataStore.data.map {
            it[danmakuPreferences.enable] ?: false
        }.collectAsState(initial = true).value
    } else {
        true
    }

    ProvidePreferenceLocals(
        flow = rememberPreferenceFlow(dataStore)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            if (danmakuPreferences.name != "default") {
                switchPreference(
                    key = danmakuPreferences.enable.name,
                    title = {
                        Text(text = "Enable custom settings")
                    },
                    defaultValue = false,
                )
            }
            preferenceCategory(
                key = "display",
                title = {
                    Text(text = "Display")
                }
            )
            switchPreference(
                key = danmakuPreferences.show.name,
                enabled = {
                    enableSetting
                },
                title = {
                    Text(text = "Show Danmaku")
                },
                defaultValue = true,
            )
            switchPreference(
                key = danmakuPreferences.r2lShow.name,
                enabled = {
                    enableSetting
                },
                title = {
                    Text(text = "Scrolling Danmaku")
                },
                defaultValue = true,
            )
            switchPreference(
                key = danmakuPreferences.ftShow.name,
                enabled = {
                    enableSetting
                },
                title = {
                    Text(text = "Top Danmaku")
                },
                defaultValue = true,
            )
            switchPreference(
                key = danmakuPreferences.fbShow.name,
                enabled = {
                    enableSetting
                },
                title = {
                    Text(text = "Bottom Danmaku")
                },
                defaultValue = true,
            )
            switchPreference(
                key = danmakuPreferences.specialShow.name,
                enabled = {
                    enableSetting
                },
                title = {
                    Text(text = "Advanced Danmaku")
                },
                defaultValue = true,
            )
            // 滚动弹幕最大行数
            sliderIntPreference(
                key = danmakuPreferences.r2lMaxLine.name,
                enabled = {
                    enableSetting
                },
                defaultValue = 0,
                title = { Text(text = "Max scrolling Danmaku lines") },
                valueRange = 0..20,
                valueSteps = 19,
                valueText = {
                    if (it == 0) {
                        Text(text = "Unlimited")
                    } else {
                        Text(text = if (it == 1) "1 line" else "%d lines".format(it))
                    }
                }
            )
            // 顶部弹幕最大行数
            sliderIntPreference(
                key = danmakuPreferences.ftMaxLine.name,
                enabled = {
                    enableSetting
                },
                defaultValue = 0,
                title = { Text(text = "Max top Danmaku lines") },
                valueRange = 0..20,
                valueSteps = 19,
                valueText = {
                    if (it == 0) {
                        Text(text = "Unlimited")
                    } else {
                        Text(text = if (it == 1) "1 line" else "%d lines".format(it))
                    }
                }
            )
            // 底部弹幕最大行数
            sliderIntPreference(
                key = danmakuPreferences.fbMaxLine.name,
                enabled = {
                    enableSetting
                },
                defaultValue = 0,
                title = { Text(text = "Max bottom Danmaku lines") },
                valueRange = 0..20,
                valueSteps = 19,
                valueText = {
                    if (it == 0) {
                        Text(text = "Unlimited")
                    } else {
                        Text(text = if (it == 1) "1 line" else "%d lines".format(it))
                    }
                }
            )

            preferenceCategory(
                key = "font",
                title = {
                    Text(text = "Font")
                }
            )
            // 字体大小
            sliderPreference(
                key = danmakuPreferences.fontSize.name,
                enabled = {
                    enableSetting
                },
                defaultValue = 1f,
                title = { Text(text = "Font size") },
                valueRange = 0.1f..4f,
                valueSteps = 24,
                valueText = {
                    Text(text = "%.1fx".format(it))
                }
            )
            // 不透明度
            sliderPreference(
                key = danmakuPreferences.opacity.name,
                enabled = {
                    enableSetting
                },
                defaultValue = 1f,
                title = { Text(text = "Font opacity") },
                valueRange = 0f..1f,
                valueSteps = 99,
                valueText = {
                    Text(text = "${(it * 100).toInt()}%")
                }
            )

            preferenceCategory(
                key = "speed",
                title = {
                    Text(text = "Speed")
                }
            )
            // 弹幕速度
            sliderPreference(
                key = danmakuPreferences.speed.name,
                enabled = {
                    enableSetting
                },
                defaultValue = 1f,
                title = { Text(text = "Danmaku speed") },
                valueRange = 0.1f..2f,
                valueSteps = 18,
                valueText = {
                    Text(text = "%.1fx".format(it))
                }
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