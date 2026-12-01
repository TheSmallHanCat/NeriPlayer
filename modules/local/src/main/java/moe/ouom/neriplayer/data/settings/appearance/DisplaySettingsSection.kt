package moe.ouom.neriplayer.data.settings.appearance

import moe.ouom.neriplayer.common.R as CoreCommonR
import moe.ouom.neriplayer.ksp.annotations.AutoSetting
import moe.ouom.neriplayer.ksp.annotations.AutoSettingIcon
import moe.ouom.neriplayer.ksp.annotations.autoSwitchSetting

/** 显示分区里不依赖自定义 UI 的开关, 从 AutoSettingsSchema 拆出以控制单文件行数 */
abstract class DisplaySettingsSection protected constructor() {
    @AutoSetting(order = 75)
    val nowPlayingCommentEntryEnabled = autoSwitchSetting(
        key = "nowplaying_comment_entry_enabled",
        defaultValue = true,
        titleRes = CoreCommonR.string.settings_nowplaying_comment_entry,
        descriptionRes = CoreCommonR.string.settings_nowplaying_comment_entry_desc,
        icon = AutoSettingIcon.Subtitles
    )
}
