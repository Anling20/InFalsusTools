package cn.anling.inftool.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.rememberWindowState
import cn.anling.inftool.app.model.UpdateInfo
import cn.anling.inftool.state.AppState
import cn.anling.inftool.state.GameRecordsState
import cn.anling.inftool.core.rating.findHighScores
import cn.anling.inftool.infrastructure.repository.AchievementsImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialOverlayRepository
import cn.anling.inftool.core.i18n.LocalizationContext
import dev.nucleusframework.application.DecoratedWindow
import dev.nucleusframework.application.NucleusApplicationScope
import dev.nucleusframework.taskbarprogress.tao.rememberTaoTaskbarProgress
import dev.nucleusframework.updater.NucleusUpdater
import dev.nucleusframework.window.WindowBackground
import kotlinx.coroutines.launch

@Composable
context(
    appState: AppState,
    gameRecordsState: GameRecordsState,
    _: LocalizationContext,
)
fun NucleusApplicationScope.AppShell(
    updater: NucleusUpdater,
    potentialOverlayRepository: PotentialOverlayRepository,
    potentialImageRepository: PotentialImageRepository,
    achievementsImageRepository: AchievementsImageRepository,
) {
    val windowState = rememberWindowState(
        size = DpSize(
            width = 1280.dp,
            height = 900.dp,
        ),
    )
    DecoratedWindow(
        onCloseRequest = ::exitApplication,
        state = windowState,
        title = "In Falsus Tools",
    ) {
        val scope = rememberCoroutineScope()
        var updateInfo by remember { mutableStateOf<UpdateInfo?>(null) }
        val taskbar = rememberTaoTaskbarProgress()
        val appShellState = appState.appShellState
        WindowBackground(MaterialTheme.colorScheme.background)
        HomeShell(
            updateInfo = updateInfo,
            onMinimum = { windowState.isMinimized = true },
            onQuit = ::exitApplication,
            version = updater.currentVersion,
            potentialOverlayRepository = potentialOverlayRepository,
            potentialImageRepository = potentialImageRepository,
            achievementsImageRepository = achievementsImageRepository,
            onUploadData = {
                scope.launch {
                    HomeActions.uploadPlayData(
                        username = appState.settingsState.username,
                        highScores = gameRecordsState.historyRecords.findHighScores()
                    )
                }
            },
            onCheckUpdate = {
                scope.launch {
                    appShellState.onWaitingChanged(true)
                    HomeActions.checkUpdate(
                        scope = scope,
                        updater = updater,
                        onChangeUpdateInfo = { updateInfo = it },
                        snackbarHostState = appShellState.snackbarHostState,
                        taskbar = taskbar,
                    )
                    appShellState.onWaitingChanged(false)
                }
            },
            onHistoryVersions = HomeActions::openRelease,
            onOpenDataFolder = HomeActions::openDataFolder,
            onOpenGitHub = HomeActions::openGitHub,

        )

        LaunchedEffect(Unit) {
            checkForUpdates(
                scope = scope,
                updater = updater,
                onChangeUpdateInfo = { updateInfo = it },
                snackbarHostState = appShellState.snackbarHostState,
                taskbar = taskbar,
            )
        }
    }
}
