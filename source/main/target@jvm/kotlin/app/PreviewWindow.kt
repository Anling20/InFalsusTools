package cn.anling.inftool.app

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.rememberWindowState
import cn.anling.inftool.ui.render.AchievementsImage
import cn.anling.inftool.core.model.Difficult
import cn.anling.inftool.state.AppState
import cn.anling.inftool.ui.render.PotentialImage
import cn.anling.inftool.state.GameRecordsState
import cn.anling.inftool.feature.achievements_image.AchievementsImageState
import cn.anling.inftool.feature.potential_image.PotentialImageState
import cn.anling.inftool.core.rating.findHighScores
import cn.anling.inftool.core.i18n.LocalizationContext
import dev.nucleusframework.application.DecoratedWindow
import dev.nucleusframework.window.TitleBar
import dev.nucleusframework.window.WindowBackground

@Composable
context(appState: AppState, gameRecordsState: GameRecordsState, _: LocalizationContext)
internal fun PotentialImagePreviewWindow(state: PotentialImageState) {
    val uiState by state.uiState.collectAsState()
    DecoratedWindow(
        onCloseRequest = { appState.displayingB30Preview = false },
        state = rememberWindowState(),
        title = "Potential Preview",
    ) {
        WindowBackground(MaterialTheme.colorScheme.background)
        TitleBar {
            Text("Potential Preview", Modifier.align(Alignment.CenterHorizontally))
        }
        PotentialImage(
            useNeoCard = uiState.useNeoCard,
            username = appState.settingsState.username,
            potential = gameRecordsState.potential,
            algorithm = appState.settingsState.potentialAlgorithm,
            contents = appState.settingsState.potentialAlgorithm.contents(
                histories = gameRecordsState.historyRecords,
                constantTable = appState.settingsState.constantTable,
            ),
        )
    }
}

@Composable
context(appState: AppState, gameRecordsState: GameRecordsState, _: LocalizationContext)
internal fun AchievementsImagePreviewWindow(state: AchievementsImageState) {
    val uiState by state.uiState.collectAsState()
    DecoratedWindow(
        onCloseRequest = { appState.displayingAchievementsPreview = false },
        state = rememberWindowState(),
        title = "Achievements Preview",
    ) {
        WindowBackground(MaterialTheme.colorScheme.background)
        TitleBar {
            Text("Achievements Preview", Modifier.align(Alignment.CenterHorizontally))
        }
        val difficulties = buildList {
            if (uiState.minDifficultSelect) {
                add(Difficult.MIN)
            }
            if (uiState.evoDifficultSelect) {
                add(Difficult.EVO)
            }
            if (uiState.ultDifficultSelect) {
                add(Difficult.ULT)
            }
            if (uiState.fbdDifficultSelect) {
                add(Difficult.FBD)
            }
        }
        AchievementsImage(
            useNeoCard = uiState.useNeoCard,
            username = appState.settingsState.username,
            potential = gameRecordsState.potential,
            algorithm = appState.settingsState.potentialAlgorithm,
            highScores = gameRecordsState.historyRecords.findHighScores(),
            constantTable = appState.settingsState.constantTable,
            min = uiState.minLevelLimit,
            max = uiState.maxLevelLimit,
            difficulties = difficulties,
        )
    }
}
