package moe.ouom.neriplayer.data.settings.navigation

import moe.ouom.neriplayer.common.R as CoreCommonR
import moe.ouom.neriplayer.data.model.settings.navigation.DEFAULT_LIBRARY_TAB
import moe.ouom.neriplayer.ksp.annotations.AutoSetting
import moe.ouom.neriplayer.ksp.annotations.AutoSettingIcon
import moe.ouom.neriplayer.ksp.annotations.SettingUiType
import moe.ouom.neriplayer.ksp.annotations.SettingValueType
import moe.ouom.neriplayer.ksp.annotations.autoSetting
import moe.ouom.neriplayer.ksp.annotations.autoStringSetting

/** 个性化分区里决定启动落点的设置, 从 AutoSettingsSchema 拆出以控制单文件行数 */
abstract class PersonalizationSettingsSection protected constructor() {
    @AutoSetting(
        key = "default_start_destination",
        type = SettingValueType.String,
        defaultString = "home",
        order = 10,
        ui = SettingUiType.Custom
    )
    val defaultStartDestination = autoSetting(
        titleRes = CoreCommonR.string.settings_default_start_screen,
        descriptionRes = CoreCommonR.string.settings_default_start_screen_desc
    )

    @AutoSetting(order = 15, ui = SettingUiType.Custom)
    val defaultLibraryTab = autoStringSetting(
        key = "default_library_tab",
        defaultValue = DEFAULT_LIBRARY_TAB,
        titleRes = CoreCommonR.string.settings_default_library_tab,
        descriptionRes = CoreCommonR.string.settings_default_library_tab_desc,
        icon = AutoSettingIcon.LibraryMusic
    )
}
