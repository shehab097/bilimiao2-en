package cn.a10miaomiao.bilimiao.compose.components.player.videoplayer.gesture

import androidx.compose.runtime.Immutable

/**
 * 帮助浮层里的一行键位说明.
 *
 * @param keys 键位文本, 例如 `"Shift + ← / →"`
 * @param label 该键位的动作说明
 */
@Immutable
data class PlayerShortcutItem(val keys: String, val label: String)

/**
 * 帮助浮层里的一个分组, 例如「进度」.
 */
@Immutable
data class PlayerShortcutGroup(val title: String, val items: List<PlayerShortcutItem>)

/**
 * 播放器键盘快捷键的键位表.
 *
 * 与 [playerKeyboardShortcuts] 实际注册的键位保持一致: 新增/修改快捷键时必须同步更新这里,
 * 否则帮助浮层会展示不存在的按键。
 */
val playerKeyboardShortcutGroups: List<PlayerShortcutGroup> = listOf(
    PlayerShortcutGroup(
        title = "Playback",
        items = listOf(
            PlayerShortcutItem("Space / K", "Play / Pause"),
            PlayerShortcutItem("H / ?", "Show / Hide shortcuts"),
        ),
    ),
    PlayerShortcutGroup(
        title = "Seek",
        items = listOf(
            PlayerShortcutItem("← / →", "Seek back / forward 5s"),
            PlayerShortcutItem("Shift + ← / →", "Seek back / forward 30s"),
            PlayerShortcutItem("PageUp / PageDown", "Seek forward / back 30s"),
            PlayerShortcutItem("Home / End", "Jump to start / end"),
            PlayerShortcutItem("1 - 9 / 0", "Jump to 10% - 90% / 0%"),
        ),
    ),
    PlayerShortcutGroup(
        title = "Volume & Speed",
        items = listOf(
            PlayerShortcutItem("↑ / ↓", "Volume +10% / -10%"),
            PlayerShortcutItem("Shift + ↑ / ↓", "Volume +1% / -1%"),
            PlayerShortcutItem("A / D", "Speed -0.1x / +0.1x"),
            PlayerShortcutItem("S", "Reset speed to 1.0x"),
            PlayerShortcutItem("M", "Toggle mute"),
        ),
    ),
    PlayerShortcutGroup(
        title = "Display",
        items = listOf(
            PlayerShortcutItem("F", "Toggle fullscreen"),
            PlayerShortcutItem("Esc", "Exit fullscreen"),
            PlayerShortcutItem("B", "Toggle danmaku"),
        ),
    ),
)
