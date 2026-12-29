package cn.anling.inftool.app

import cn.anling.inftool.state.AppShellState
import cn.anling.inftool.state.AppState
import cn.anling.inftool.state.GameRecordsState
import cn.anling.inftool.infrastructure.filesystem.locateInitialSaveFile
import cn.anling.inftool.infrastructure.repository.AchievementsImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialOverlayRepository
import cn.anling.inftool.infrastructure.repository.SettingsRepository
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.defaultLocalizationContainers
import cn.anling.inftool.infrastructure.settings.createPlatformSettings
import cn.anling.inftool.state.SettingsState
import com.russhwolf.settings.Settings
import io.github.vinceglb.filekit.absolutePath
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.*

data class AppGraph(
    val settings: Settings,
    val httpClient: HttpClient,
    val settingsState: SettingsState,
    val appState: AppState,
    val gameRecordsState: GameRecordsState,
    val localizationContext: LocalizationContext,
    val potentialOverlayRepository: PotentialOverlayRepository,
    val potentialImageRepository: PotentialImageRepository,
    val achievementsImageRepository: AchievementsImageRepository,
)

fun createAppGraph(): AppGraph {
    val settings = createPlatformSettings()
    val httpClient = HttpClient(CIO) {
        install(HttpTimeout) {
            requestTimeoutMillis = 10000
        }
        install(HttpRequestRetry) {
            retryOnServerErrors(maxRetries = 3)
            exponentialDelay()
        }
    }
    val repository = SettingsRepository(
        settings = settings,
        client = httpClient,
        initialSaveFile = locateInitialSaveFile().absolutePath(),
    )
    val appShellState = AppShellState()
    val settingsState = SettingsState(repository)
    val potentialOverlayRepository = PotentialOverlayRepository(settings)
    val potentialImageRepository = PotentialImageRepository(settings)
    val achievementsImageRepository = AchievementsImageRepository(settings)

    val appState = AppState(
        appShellState = appShellState,
        settingsState = settingsState,
        startedPotentialWindow = potentialOverlayRepository.autoStart,
    )
    val gameRecordsState = GameRecordsState()

    return AppGraph(
        settings = settings,
        httpClient = httpClient,
        settingsState = settingsState,
        appState = appState,
        gameRecordsState = gameRecordsState,
        localizationContext = LocalizationContext(
            language = settingsState.language,
            containers = defaultLocalizationContainers,
        ),
        potentialOverlayRepository = potentialOverlayRepository,
        potentialImageRepository = potentialImageRepository,
        achievementsImageRepository = achievementsImageRepository,
    )
}
