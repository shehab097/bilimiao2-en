package cn.a10miaomiao.bilimiao.compose.pages.setting

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import cn.a10miaomiao.bilimiao.compose.base.ComposePage
import cn.a10miaomiao.bilimiao.compose.common.diViewModel
import cn.a10miaomiao.bilimiao.compose.common.localContentInsets
import cn.a10miaomiao.bilimiao.compose.common.mypage.PageConfig
import cn.a10miaomiao.bilimiao.compose.common.navigation.PageNavigation
import cn.a10miaomiao.bilimiao.compose.common.platform.AppInfo
import cn.a10miaomiao.bilimiao.compose.common.platform.DensitySettingLauncher
import cn.a10miaomiao.bilimiao.compose.common.platform.FileStorage
import cn.a10miaomiao.bilimiao.compose.common.preference.rememberPreferenceFlow
import cn.a10miaomiao.bilimiao.compose.components.preference.imageCachePreference
import cn.a10miaomiao.bilimiao.compose.pages.filter.FilterSettingPage
import cn.a10miaomiao.bilimiao.compose.platform.LocalPlatformContext
import com.a10miaomiao.bilimiao.comm.datastore.SettingPreferences
import com.a10miaomiao.bilimiao.comm.datastore.appDataStore
import com.a10miaomiao.bilimiao.comm.entity.miao.MiaoSettingInfo
import com.a10miaomiao.bilimiao.comm.miao.MiaoJson
import com.a10miaomiao.bilimiao.comm.store.UserStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.serialization.Serializable
import cn.a10miaomiao.bilimiao.compose.common.preference.ProvidePreferenceLocals
import cn.a10miaomiao.bilimiao.compose.common.preference.preference
import cn.a10miaomiao.bilimiao.compose.common.preference.preferenceCategory
import cn.a10miaomiao.bilimiao.compose.common.preference.switchPreference
import org.kodein.di.compose.rememberInstance
import org.kodein.di.DI
import org.kodein.di.DIAware
import org.kodein.di.instance
import org.kodein.di.instanceOrNull

@Serializable
class SettingPage : ComposePage {

    @Composable
    override fun Content() {
        val viewModel: SettingPageViewModel = diViewModel { SettingPageViewModel(it) }
        SettingPageContent(viewModel)
    }
}

private class SettingPageViewModel(
    override val di: DI,
) : ViewModel(), DIAware {

    private val appInfo by instance<AppInfo>()
    private val fileStorage by instance<FileStorage>()
    private val pageNavigation by instance<PageNavigation>()
    /** 应用内 DPI 设置页入口，仅绑定了实现的平台（Android）可用 */
    private val densitySettingLauncher: DensitySettingLauncher? by instanceOrNull<DensitySettingLauncher>()

    val moreSettingList = MutableStateFlow(listOf<MiaoSettingInfo>())

    val versionName: String = appInfo.versionName

    val supportsDensitySetting: Boolean get() = densitySettingLauncher != null

    init {
        loadMoreSettingList()
    }

    private fun loadMoreSettingList() {
        try {
            val jsonStr = fileStorage.readText("settingList.json") ?: return
            moreSettingList.value = MiaoJson.fromJson<List<MiaoSettingInfo>>(jsonStr)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun preferenceClick(item: MiaoSettingInfo, openUrl: (String) -> Unit) {
        openUrl(item.url)
    }

    fun toThemePage() {
        pageNavigation.navigate(ThemeSettingPage())
    }

    fun toDensitySettingPage() {
        densitySettingLauncher?.openDensitySetting()
    }

    fun toHomeSettingPage() {
        pageNavigation.navigate(HomeSettingPage())
    }

    fun toVideoSettingPage() {
        pageNavigation.navigate(VideoSettingPage())
    }

    fun toDanmakuSettingPage() {
        pageNavigation.navigate(DanmakuSettingPage())
    }

    fun toFilterSettingPage() {
        pageNavigation.navigate(FilterSettingPage())
    }

    fun toFlagsSettingPage() {
        pageNavigation.navigate(FlagsSettingPage())
    }

    fun toAboutPage() {
        pageNavigation.navigate(AboutPage())
    }
}


@Composable
private fun SettingPageContent(
    viewModel: SettingPageViewModel
) {
    PageConfig(
        title = "Settings"
    )
    val userStore: UserStore by rememberInstance()
    val userState = userStore.stateFlow.collectAsState().value
    val windowInsets = localContentInsets()
    val platformContext = LocalPlatformContext.current
    val moreSettingList by viewModel.moreSettingList.collectAsState()

    val dataStore = remember {
        appDataStore
    }
    val showLogoutDialog = remember {
        mutableStateOf(false)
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
                key = "general",
                title = {
                    Text( "General")
                }
            )
            switchPreference(
                key = SettingPreferences.IsBestRegion.name,
                defaultValue = false,
                title = {
                    Text( "Use Legacy Categories")
                },
                summary = {
                    Text("Do you know why snow is white?")
                }
            )
            switchPreference(
                key = SettingPreferences.IsLockScreenOrientationPortrait.name,
                defaultValue = false,
                title = {
                    Text( "Lock App in Portrait")
                },
                summary = {
                    Text("Doesn't affect fullscreen orientation")
                }
            )
            preference(
                key = "theme",
                title = {
                    Text("Change Theme")
                },
                summary = {
                    Text("Do you know why snow is white?")
                },
                onClick = viewModel::toThemePage,
            )
            if (viewModel.supportsDensitySetting) {
                preference(
                    key = "density_setting",
                    title = {
                        Text("In-App DPI Settings")
                    },
                    summary = {
                        Text("Adjust UI scaling and font size")
                    },
                    onClick = viewModel::toDensitySettingPage,
                )
            }
            preference(
                key = "home",
                title = {
                    Text("Home Settings")
                },
                summary = {
                    Text("The whole universe will flicker for you")
                },
                onClick = viewModel::toHomeSettingPage
            )
            preference(
                key = "video",
                title = {
                    Text("Playback Settings")
                },
                summary = {
                    Text("Caffè Latte, Caffè Mocha, Cappuccino!")
                },
                onClick = viewModel::toVideoSettingPage
            )
            preference(
                key = "danmaku",
                title = {
                    Text("Danmaku Settings")
                },
                summary = {
                    Text("A believing heart is your magic")
                },
                onClick = viewModel::toDanmakuSettingPage,
            )
            preference(
                key = "filter",
                title = {
                    Text("Filter Management")
                },
                summary = {
                    Text("Applies to Time Machine, Recommended, and Popular")
                },
                onClick = viewModel::toFilterSettingPage
            )
            switchPreference(
                key = SettingPreferences.IsAutoCheckVersion.name,
                title = {
                    Text("Auto-Check for Updates")
                },
                summary = {
                    Text("There's nothing to fear anymore")
                },
                defaultValue = true,
            )
            imageCachePreference(
                key = "image_cache",
            )

            preference(
                key = "flags_setting",
                title = {
                    Text("Experimental Features")
                },
                summary = {
                    Text("Natural Selection, Ahead Four!")
                },
                onClick = viewModel::toFlagsSettingPage,
            )

            preferenceCategory(
                key = "other",
                title = {
                    Text("Other")
                }
            )
            preference(
                key = "about",
                title = {
                    Text("About")
                },
                summary = {
                    Text("Version: ${viewModel.versionName}")
                },
                onClick = viewModel::toAboutPage
            )
            moreSettingList.forEach {
                if (it.type == "pref") {
                    preference(
                        key = it.name,
                        title = {
                            Text(text = it.title)
                        },
                        summary = {
                            Text(text = it.summary)
                        },
                        onClick = {
                            viewModel.preferenceClick(it) { url ->
                                platformContext.openUrl(url)
                            }
                        },
                    )
                }
            }
            if (userState.isLogin()) {
                preference(
                    key = "logout",
                    title = {
                        Text(
                            text = "Log Out",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            color = Color.Red,
                        )
                    },
                    onClick = {
                        showLogoutDialog.value = true
                    }
                )
             }

            item("bottom") {
                Spacer(
                    modifier = Modifier.height(
                        windowInsets.bottom
                    )
                )
            }
        }
    }

    if (showLogoutDialog.value) {
        AlertDialog(
            title = {
                Text(text = "Notice")
            },
            text = {
                Text(text = "Are you sure you want to log out?")
            },
            onDismissRequest = {
                showLogoutDialog.value = false
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        userStore.logout()
                        showLogoutDialog.value = false
                    }
                ) {
                    Text(text = "Confirm")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog.value = false
                    }
                ) {
                    Text(text = "Cancel")
                }
            }
        )
    }
}
