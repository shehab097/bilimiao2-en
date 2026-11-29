package com.a10miaomiao.bilimiao.activity

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import cn.a10miaomiao.bilimiao.compose.BilimiaoTheme
import cn.a10miaomiao.bilimiao.compose.common.preference.rememberPreferenceFlow
import com.a10miaomiao.bilimiao.comm.datastore.SettingConstants
import com.a10miaomiao.bilimiao.comm.datastore.SettingPreferences
import com.a10miaomiao.bilimiao.comm.datastore.appDataStore
import com.a10miaomiao.bilimiao.comm.platform.getMaterialYouColor
import com.a10miaomiao.bilimiao.comm.store.AppStore

/**
 * Compose theme for standalone Activities (pages not inside the MainComposeHost composition).
 *
 * These pages cannot access the main screen's AppStore state, so they read the theme
 * configuration directly from DataStore and reuse [BilimiaoTheme] to produce colors
 * consistent with the main screen (theme color, light/dark mode).
 */
@Composable
fun BilimiaoActivityTheme(
    content: @Composable () -> Unit,
) {
    val preferences by rememberPreferenceFlow(appDataStore).collectAsState()
    val themeType = preferences.get<Int>(SettingPreferences.ThemeType.name)
        ?: SettingConstants.THEME_TYPE_DEFAULT
    val themeColor = if (themeType == SettingConstants.THEME_TYPE_DYNAMIC_COLOR) {
        getMaterialYouColor()
    } else {
        (preferences.get<Long>(SettingPreferences.ThemeColor.name) ?: DEFAULT_THEME_COLOR).toInt()
    }
    BilimiaoTheme(
        appState = AppStore.State(
            theme = AppStore.ThemeSettingState(
                color = themeColor,
                type = themeType,
                darkMode = preferences.get<Int>(SettingPreferences.ThemeDarkMode.name) ?: 0,
            )
        ),
        content = content,
    )
}

private const val DEFAULT_THEME_COLOR = 0xFFFB7299L
