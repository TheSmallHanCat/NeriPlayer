package moe.ouom.neriplayer.ui.screen.tab.settings.appearance

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import moe.ouom.neriplayer.common.R as CoreCommonR
import moe.ouom.neriplayer.data.model.settings.navigation.DEFAULT_LIBRARY_TAB
import moe.ouom.neriplayer.data.settings.generated.AutoSettingsKeys
import moe.ouom.neriplayer.data.settings.generated.AutoSettingsMetadata
import moe.ouom.neriplayer.data.settings.generated.AutoSettingsRepository
import moe.ouom.neriplayer.platform.youtube.config.YouTubeFeatureGate
import moe.ouom.neriplayer.ui.component.overlay.ScrollableDialogColumn
import moe.ouom.neriplayer.ui.screen.tab.library.libraryTabDisplayOrder
import moe.ouom.neriplayer.ui.screen.tab.library.resolveDefaultLibraryTab
import moe.ouom.neriplayer.ui.screen.tab.library.storageValue
import moe.ouom.neriplayer.ui.screen.tab.settings.miuix.MiuixSettingsChoiceRow
import moe.ouom.neriplayer.ui.screen.tab.settings.miuix.MiuixSettingsDialog
import moe.ouom.neriplayer.ui.screen.tab.settings.miuix.MiuixSettingsTextButton
import moe.ouom.neriplayer.ui.settings.AutoSettingsListItem

/** 媒体库默认标签: 可选项与媒体库当前显示的一级标签一致, 已保存的标签不再显示时按本地呈现 */
@Composable
internal fun SettingsDefaultLibraryTabItem(
    autoSettingsRepository: AutoSettingsRepository,
    internationalEnabled: Boolean,
    onTabChange: (String) -> Unit,
    highlightTargetId: String?,
    highlightPulse: Int,
    onHighlightFinished: (() -> Unit)?
) {
    val storedTab by autoSettingsRepository.defaultLibraryTabFlow.collectAsState(initial = DEFAULT_LIBRARY_TAB)
    val youtubeEnabled by autoSettingsRepository.youtubeEnabledFlow
        .collectAsState(initial = YouTubeFeatureGate.isEnabled())
    val tabs = remember(internationalEnabled, youtubeEnabled) {
        libraryTabDisplayOrder(internationalEnabled, youtubeEnabled)
    }
    val selectedTab = resolveDefaultLibraryTab(storedTab, tabs)
    var showDialog by remember { mutableStateOf(false) }

    AutoSettingsListItem(
        setting = AutoSettingsMetadata.requireSetting(AutoSettingsKeys.DEFAULT_LIBRARY_TAB),
        supportingContent = {
            Text(
                stringResource(
                    CoreCommonR.string.settings_default_library_tab_current,
                    stringResource(selectedTab.labelResId)
                )
            )
        },
        highlightTargetId = highlightTargetId,
        highlightPulse = highlightPulse,
        onHighlightFinished = onHighlightFinished,
        onClick = { showDialog = true }
    )

    if (showDialog) {
        MiuixSettingsDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(stringResource(CoreCommonR.string.settings_default_library_tab)) },
            text = {
                ScrollableDialogColumn {
                    tabs.forEach { tab ->
                        MiuixSettingsChoiceRow(
                            title = stringResource(tab.labelResId),
                            selected = tab == selectedTab,
                            onClick = {
                                onTabChange(tab.storageValue)
                                showDialog = false
                            }
                        )
                    }
                }
            },
            confirmButton = {
                MiuixSettingsTextButton(
                    onClick = { showDialog = false },
                    text = { Text(stringResource(CoreCommonR.string.action_close)) }
                )
            }
        )
    }
}
