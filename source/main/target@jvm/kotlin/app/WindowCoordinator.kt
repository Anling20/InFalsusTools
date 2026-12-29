package cn.anling.inftool.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import cn.anling.inftool.core.model.AddressContainer
import cn.anling.inftool.state.AppState
import cn.anling.inftool.state.GameRecordsState
import cn.anling.inftool.feature.achievements_image.AchievementsImageState
import cn.anling.inftool.feature.potential_image.PotentialImageState
import cn.anling.inftool.feature.potential_overlay.PotentialOverlayState
import cn.anling.inftool.feature.potential_overlay.potentialWindow
import cn.anling.inftool.infrastructure.repository.AchievementsImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialOverlayRepository
import cn.anling.inftool.core.i18n.LocalizationContext
import dev.nucleusframework.window.DecoratedWindowDefaults
import dev.nucleusframework.window.NucleusDecoratedWindowTheme

@Composable
context(
    appState: AppState,
    _: GameRecordsState,
    _: LocalizationContext,
)
fun windowCoordinator(
    potentialOverlayRepository: PotentialOverlayRepository,
    potentialImageRepository: PotentialImageRepository,
    achievementsImageRepository: AchievementsImageRepository,
) {
    val scope = rememberCoroutineScope()
    val potentialOverlayState = remember { PotentialOverlayState(potentialOverlayRepository, scope) }
    val potentialImageState = remember { PotentialImageState(potentialImageRepository, scope) }
    val achievementsImageState = remember { AchievementsImageState(achievementsImageRepository, scope) }

    if (appState.startedPotentialWindow) {
        val overlayUiState by potentialOverlayState.uiState.collectAsState()
        val settingsUiState by appState.settingsState.uiState.collectAsState()
        val catalog by appState.settingsState.catalog.collectAsState()
        val addressContainer = catalog?.addressMap?.get(settingsUiState.addressKey) ?: AddressContainer.empty
        context(appState.settingsState) {
            potentialWindow(
                onCloseRequest = { appState.startedPotentialWindow = false },
                scale = overlayUiState.scale,
                addressContainer = addressContainer,
                onlyDisplayInResultsScene = overlayUiState.onlyDisplayInResultsScene,
            )
        }
    }

    NucleusDecoratedWindowTheme(titleBarStyle = DecoratedWindowDefaults.lightTitleBarStyle()) {
        if (appState.displayingB30Preview) {
            PotentialImagePreviewWindow(potentialImageState)
        }

        if (appState.displayingAchievementsPreview) {
            AchievementsImagePreviewWindow(achievementsImageState)
        }
    }
}
