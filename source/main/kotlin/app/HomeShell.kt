package cn.anling.inftool.app

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import androidx.navigation3.ui.NavDisplay
import cn.anling.infalsustools.generated.resources.Res
import cn.anling.infalsustools.generated.resources.home_background
import cn.anling.infalsustools.generated.resources.minimum
import cn.anling.infalsustools.generated.resources.quit
import cn.anling.inftool.app.model.UpdateInfo
import cn.anling.inftool.state.AppState
import cn.anling.inftool.state.GameRecordsState
import cn.anling.inftool.feature.achievements_image.AchievementsImageFeature
import cn.anling.inftool.feature.achievements_image.AchievementsImageState
import cn.anling.inftool.feature.game_tweak.GameTweakFeature
import cn.anling.inftool.feature.game_tweak.GameTweakState
import cn.anling.inftool.feature.more.MoreFeature
import cn.anling.inftool.feature.more.MoreState
import cn.anling.inftool.feature.play_histories.PlayHistoriesFeature
import cn.anling.inftool.feature.play_histories.PlayHistoriesState
import cn.anling.inftool.feature.potential_image.PotentialImageFeature
import cn.anling.inftool.feature.potential_image.PotentialImageState
import cn.anling.inftool.feature.potential_overlay.PotentialOverlayFeature
import cn.anling.inftool.feature.potential_overlay.PotentialOverlayState
import cn.anling.inftool.feature.ranking.RankingFeature
import cn.anling.inftool.feature.ranking.RankingState
import cn.anling.inftool.feature.settings.SettingsFeature
import cn.anling.inftool.core.rating.findHighScores
import cn.anling.inftool.infrastructure.repository.AchievementsImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialImageRepository
import cn.anling.inftool.infrastructure.repository.PotentialOverlayRepository
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.ui.components.HomeSideBarContent
import cn.anling.inftool.ui.components.ModuleSideBarContent
import cn.anling.inftool.ui.theme.AppTheme
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.material3.Material3
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import dev.nucleusframework.window.windowDragArea
import org.jetbrains.compose.resources.painterResource

@Composable
context(appState: AppState, _: GameRecordsState, _: LocalizationContext)
fun HomeShell(
    updateInfo: UpdateInfo?,
    onMinimum: () -> Unit,
    onQuit: () -> Unit,
    version: String,
    potentialOverlayRepository: PotentialOverlayRepository,
    potentialImageRepository: PotentialImageRepository,
    achievementsImageRepository: AchievementsImageRepository,
    onUploadData: () -> Unit,
    onCheckUpdate: () -> Unit,
    onHistoryVersions: () -> Unit,
    onOpenDataFolder: () -> Unit,
    onOpenGitHub: () -> Unit,
) {
    val backStack = remember { mutableStateListOf<AppRoute>(AppRoute.Home) }
    val appShellState = appState.appShellState
    val appShellUiState by appShellState.uiState.collectAsState()

    AppTheme(false) {
        Box {
            val backgroundHazeState = rememberHazeState()
            val waitingHazeState = rememberHazeState()
            Image(
                painter = painterResource(Res.drawable.home_background),
                contentDescription = null,
                alignment = Alignment.BottomCenter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .hazeSource(backgroundHazeState)
                    .hazeSource(waitingHazeState),
            )
            Scaffold(
                snackbarHost = {
                    SnackbarHost(appShellState.snackbarHostState) {
                        Snackbar(
                            snackbarData = it,
                            shape = RoundedCornerShape(16.dp),
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                },
                topBar = {
                    TopBar(
                        hazeState = backgroundHazeState,
                        onMinimum = onMinimum,
                        onQuit = onQuit,
                    )
                },
                containerColor = Color.Transparent,
                modifier = Modifier.hazeSource(waitingHazeState),
            ) { paddingValues ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(24.dp),
                ) {
                    SideBarSelect(
                        hazeState = backgroundHazeState,
                        backStack = backStack,
                    )
                    ContentContainer(
                        hazeState = backgroundHazeState,
                        backStack = backStack,
                        state = appState,
                        version = version,
                        potentialOverlayRepository = potentialOverlayRepository,
                        potentialImageRepository = potentialImageRepository,
                        achievementsImageRepository = achievementsImageRepository,
                        onUploadData = onUploadData,
                        onCheckUpdate = onCheckUpdate,
                        onHistoryVersions = onHistoryVersions,
                        onOpenDataFolder = onOpenDataFolder,
                        onOpenGitHub = onOpenGitHub,
                    )
                }
            }
            AppOverlays(
                waiting = appShellUiState.waiting,
                updateInfo = updateInfo,
                waitingHazeState = waitingHazeState,
            )
        }
    }
}

@Composable
context(_: LocalizationContext)
private fun TopBar(
    hazeState: HazeState,
    onMinimum: () -> Unit,
    onQuit: () -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .windowDragArea()
            .hazeBlur(
                input = HazeInput.Sources(hazeState),
                style = HazeBlurStyle.Material3 {
                    blurRadius(8.dp)
                }
            )
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6F))
            .padding(16.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(9.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .size(67.5.dp, 24.dp)
                .padding(start = 4.5.dp),
        ) {

        }
        Text(
            text = i18n("title"),
            fontSize = 20.sp,
            textAlign = TextAlign.Center,
            lineHeight = 24.sp,
            maxLines = 1,
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp, alignment = Alignment.End),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.size(67.5.dp, 24.dp),
        ) {
            Icon(
                painter = painterResource(Res.drawable.minimum),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onMinimum),
            )
            Icon(
                painter = painterResource(Res.drawable.quit),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onQuit),
            )
        }
    }
}

@Composable
context(_: LocalizationContext)
private fun SideBarSelect(
    hazeState: HazeState,
    backStack: SnapshotStateList<AppRoute>,
) {
    val route = backStack.lastOrNull() ?: AppRoute.Home
    AnimatedContent(
        targetState = route,
        contentKey = { it is AppRoute.Module },
    ) { route ->
        when (route) {
            is AppRoute.Module -> ModuleSideBarContent(
                hazeState = hazeState,
                onBack = {
                    val index = backStack.indexOfLast { it !is AppRoute.Module }
                    when (index >= 0) {
                        true -> while (backStack.lastIndex > index) {
                            backStack.removeAt(backStack.lastIndex)
                        }

                        else -> {
                            backStack.clear()
                            backStack.add(AppRoute.Home)
                        }
                    }
                },
                destination = route.child,
                onDestinationChanged = { child ->
                    val moduleRoute = AppRoute.Module(child)
                    when (backStack.lastOrNull()) {
                        is AppRoute.Module -> backStack[backStack.lastIndex] = moduleRoute
                        else -> backStack.add(moduleRoute)
                    }
                },
            )

            else -> HomeSideBarContent(
                hazeState = hazeState,
                appRoute = route,
                onAppRouteChanged = { target ->
                    when (target) {
                        is AppRoute.Module -> when (backStack.lastOrNull()) {
                            is AppRoute.Module -> backStack[backStack.lastIndex] = target
                            else -> backStack.add(target)
                        }

                        else -> {
                            backStack.clear()
                            backStack.add(target)
                        }
                    }
                },
            )
        }
    }
}

@Composable
context(gameRecordsModel: GameRecordsState, _: LocalizationContext)
private fun ContentContainer(
    hazeState: HazeState,
    backStack: SnapshotStateList<AppRoute>,
    state: AppState,
    version: String,
    potentialOverlayRepository: PotentialOverlayRepository,
    potentialImageRepository: PotentialImageRepository,
    achievementsImageRepository: AchievementsImageRepository,
    onUploadData: () -> Unit,
    onCheckUpdate: () -> Unit,
    onHistoryVersions: () -> Unit,
    onOpenDataFolder: () -> Unit,
    onOpenGitHub: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val potentialOverlayState = remember { PotentialOverlayState(potentialOverlayRepository, scope) }
    val potentialImageState = remember { PotentialImageState(potentialImageRepository, scope) }
    val achievementsImageState = remember { AchievementsImageState(achievementsImageRepository, scope) }
    val playHistoriesState = remember { PlayHistoriesState() }
    val rankingState = remember { RankingState() }
    val gameTweakState = remember { GameTweakState() }
    val moreState = remember { MoreState(version, "alpha") }
    val appShellState = state.appShellState
    val route = backStack.lastOrNull() ?: AppRoute.Home
    AnimatedVisibility(
        visible = route != AppRoute.Home,
        enter = fadeIn() + slideInVertically { it },
        exit = fadeOut() + slideOutVertically { it },
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(24.dp))
                .hazeBlur(
                    input = HazeInput.Sources(hazeState),
                    style = HazeBlurStyle.Material3 {
                        blurRadius(8.dp)
                    },
                )
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.15F))
                .padding(24.dp),
        ) {
            NavDisplay(
                backStack = backStack,
                onBack = {
                    if (backStack.size > 1) {
                        backStack.removeLastOrNull()
                    }
                },
                transitionSpec = { sidebarTransition() },
                popTransitionSpec = { sidebarTransition() },
                entryProvider = { key ->
                    when (key) {
                        AppRoute.Home -> appEntry(key) {}

                        is AppRoute.Module -> when (key.child) {
                            ModuleDestination.PotentialOverlay -> appEntry(key) {
                                PotentialOverlayFeature(
                                    state = potentialOverlayState,
                                    started = state.startedPotentialWindow,
                                    onSwitchStarted = { state.startedPotentialWindow = !state.startedPotentialWindow },
                                )
                            }

                            ModuleDestination.PotentialImage -> appEntry(key) {
                                PotentialImageFeature(
                                    state = potentialImageState,
                                    onOpenPreview = { state.displayingB30Preview = true },
                                    onWaitingChanged = appShellState::onWaitingChanged,
                                    potentialAlgorithm = state.settingsState.potentialAlgorithm,
                                    historyRecords = gameRecordsModel.historyRecords,
                                    constantTable = state.settingsState.constantTable,
                                    renderRequestChannel = appShellState.renderRequestChannel,
                                    snackbarHostState = appShellState.snackbarHostState,
                                    username = state.settingsState.username,
                                    potential = gameRecordsModel.potential,
                                )
                            }

                            ModuleDestination.AchievementsImage -> appEntry(key) {
                                AchievementsImageFeature(
                                    state = achievementsImageState,
                                    onOpenPreview = { state.displayingAchievementsPreview = true },
                                    onWaitingChanged = appShellState::onWaitingChanged,
                                    renderRequestChannel = appShellState.renderRequestChannel,
                                    snackbarHostState = appShellState.snackbarHostState,
                                    username = state.settingsState.username,
                                    potential = gameRecordsModel.potential,
                                    potentialAlgorithm = state.settingsState.potentialAlgorithm,
                                    highScores = gameRecordsModel.historyRecords.findHighScores(),
                                    constantTable = state.settingsState.constantTable,
                                )
                            }

                            ModuleDestination.PlayHistories -> appEntry(key) {
                                PlayHistoriesFeature(
                                    state = playHistoriesState,
                                    fullRecords = gameRecordsModel.historyRecords,
                                )
                            }

                            ModuleDestination.Ranking -> appEntry(key) {
                                RankingFeature(
                                    state = rankingState,
                                    onUploadData = onUploadData,
                                    selfName = state.settingsState.username,
                                    ranking = state.settingsState.ranking,
                                )
                            }

                            ModuleDestination.DataSummary -> appEntry(key) {}
                            ModuleDestination.InputDisplay -> appEntry(key) {}

                            ModuleDestination.GameTweak -> appEntry(key) {
                                GameTweakFeature(state = gameTweakState)
                            }
                        }

                        AppRoute.Terminal -> appEntry(key) {}

                        AppRoute.Setting -> appEntry(key) {
                            SettingsFeature(
                                state = state.settingsState,
                                onUpdateGameRecords = {
                                    gameRecordsModel.update(
                                        saveFile = state.settingsState.saveFile,
                                        algorithm = state.settingsState.potentialAlgorithm,
                                        constantTable = state.settingsState.constantTable,
                                    )
                                },
                                snackbarHostState = appShellState.snackbarHostState,
                                onWaitingChanged = appShellState::onWaitingChanged,
                            )
                        }

                        AppRoute.More -> appEntry(key) {
                            MoreFeature(
                                state = moreState,
                                onCheckUpdate = onCheckUpdate,
                                onHistoryVersions = onHistoryVersions,
                                onOpenDataFolder = onOpenDataFolder,
                                onOpenGitHub = onOpenGitHub,
                            )
                        }
                    }
                },
            )
        }
    }
}

private fun AnimatedContentTransitionScope<Scene<AppRoute>>.sidebarTransition(): ContentTransform {
    val prevOrder = initialState.metadata[AppRoute.ORDER_KEY] as? Int ?: 0
    val nextOrder = targetState.metadata[AppRoute.ORDER_KEY] as? Int ?: 0

    return ContentTransform(
        targetContentEnter = fadeIn() + slideInVertically { (nextOrder - prevOrder) * it },
        initialContentExit = fadeOut() + slideOutVertically { (prevOrder - nextOrder) * it },
    )
}

private fun appEntry(
    route: AppRoute,
    content: @Composable (AppRoute) -> Unit,
): NavEntry<AppRoute> = NavEntry(
    key = route,
    metadata = mapOf(AppRoute.ORDER_KEY to route.order),
    content = content,
)
