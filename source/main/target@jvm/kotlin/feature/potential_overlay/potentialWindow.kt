package cn.anling.inftool.feature.potential_overlay

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.rememberWindowState
import cn.anling.inftool.core.model.AddressContainer
import cn.anling.inftool.state.GameRecordsState
import cn.anling.inftool.core.util.floor
import cn.anling.inftool.state.SettingsState
import cn.anling.inftool.infrastructure.platform.ProcessMemory
import cn.anling.inftool.infrastructure.platform.getCursorPosition
import cn.anling.inftool.infrastructure.platform.getFocusingGameTranslation
import cn.anling.inftool.infrastructure.platform.getFocusingWindowPID
import cn.anling.inftool.infrastructure.platform.listGamesPID
import cn.anling.inftool.lib.core.Result
import cn.anling.inftool.lib.core.errorCatching
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.ui.components.FloatingWindow
import cn.anling.inftool.ui.components.PlayResult
import dev.nucleusframework.application.DecoratedWindow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

private const val animationTime = 50

@Composable
context(settingsState: SettingsState, gameRecordsState: GameRecordsState, _: LocalizationContext)
fun potentialWindow(
    onCloseRequest: () -> Unit,
    scale: Float,
    addressContainer: AddressContainer,
    onlyDisplayInResultsScene: Boolean,
    pollInterval: Duration = 500.milliseconds,
) {
    val windowState = rememberWindowState(
        position = WindowPosition(Alignment.TopCenter),
        size = DpSize(
            width = (768 * scale).dp,
            height = (128 * scale).dp,
        ),
    )
    var windowVisible by remember { mutableStateOf(false) }
    DecoratedWindow(
        onCloseRequest = onCloseRequest,
        state = windowState,
        visible = windowVisible,
        resizable = false,
        focusable = false,
        alwaysOnTop = true,
        undecorated = true,
        hiddenFromDock = true,
        transparent = true,
        visibleOnAllWorkspaces = true,
    ) {
        var playResult by remember { mutableStateOf<PlayResult?>(null) }

        var playingGame by remember { mutableStateOf(false) }
        var focusingGame by remember { mutableStateOf(false) }
        var cursorCovered by remember { mutableStateOf(false) }
        var inResultsScene by remember { mutableStateOf(false) }
        var visible by remember { mutableStateOf(false) }

        val density = LocalDensity.current
        val currentOnlyDisplayInResultsScene by rememberUpdatedState(onlyDisplayInResultsScene)

        LaunchedEffect(Unit) {
            // Window position change
            launch(Dispatchers.IO) {
                while (true) {
                    if (visible) {
                        val (position, size) = getFocusingGameTranslation() ?: continue
                        val x = (position.first / density.density).dp
                        val y = (position.second / density.density).dp
                        val width = (size.first / density.density).dp
                        val centeredX = x + (width / 2) - (windowState.size.width / 2)
                        windowState.position = WindowPosition(centeredX, y)
                    }
                    delay(pollInterval)
                }
            }

            // Focus detect
            launch(Dispatchers.IO) {
                while (true) {
                    focusingGame = getFocusingWindowPID() in listGamesPID()
                    val inResultsSceneVisible = when (currentOnlyDisplayInResultsScene) {
                        true -> inResultsScene
                        else -> true
                    }
                    val newVisible = focusingGame && !playingGame && !cursorCovered && inResultsSceneVisible
                    if (visible != newVisible) {
                        val oldVisible = visible
                        if (!oldVisible) {
                            windowVisible = true
                        }
                        visible = newVisible
                        nucleusWindow.setAlwaysOnTop(true)
                        nucleusWindow.toFront()
                        if (oldVisible) {
                            delay(animationTime.milliseconds)
                            windowVisible = false
                        }
                    }
                    delay(pollInterval)
                }
            }

        }

        LaunchedEffect(addressContainer) {
            launch(Dispatchers.IO) {
                val onGameSceneEntered = suspend {
                    playingGame = true
                    if (visible) {
                        visible = false
                        nucleusWindow.setAlwaysOnTop(true)
                        nucleusWindow.toFront()
                        delay(animationTime.milliseconds)
                        windowVisible = false
                    }
                }
                val onGameSceneExited = suspend {
                    playingGame = false
                    val inResultsSceneVisible = when (currentOnlyDisplayInResultsScene) {
                        true -> inResultsScene
                        else -> true
                    }
                    val newVisible = focusingGame && !cursorCovered && inResultsSceneVisible
                    if (visible != newVisible) {
                        windowVisible = true
                        visible = true
                        nucleusWindow.setAlwaysOnTop(true)
                        nucleusWindow.toFront()
                    }
                }
                val onResultsSceneEntered = suspend {
                    inResultsScene = true
                    playingGame = false
                    val newVisible = focusingGame && !cursorCovered
                    if (visible != newVisible) {
                        windowVisible = true
                        visible = true
                        nucleusWindow.setAlwaysOnTop(true)
                        nucleusWindow.toFront()
                    }

                    delay(1.seconds)
                    gameRecordsState.update(
                        saveFile = settingsState.saveFile,
                        algorithm = settingsState.potentialAlgorithm,
                        constantTable = settingsState.constantTable,
                    )

                    val oldPtt = settingsState.potentialAlgorithm.calcPotential(
                        histories = gameRecordsState.historyRecords.dropLast(1),
                        constantTable = settingsState.constantTable,
                    )
                    val newPtt = gameRecordsState.potential
                    val deltaPtt = newPtt.floor(3) - oldPtt.floor(3)
                    val (potential, level) = gameRecordsState.historyRecords.last()
                    playResult = PlayResult(
                        level = level,
                        potential = potential,
                        additionPotential = deltaPtt,
                    )
                }
                val onResultsSceneExited = suspend {
                    inResultsScene = false
                    playResult = null
                }
                val processMemoryMap = mutableMapOf<Long, ProcessMemory>()
                coroutineContext.job.invokeOnCompletion {
                    processMemoryMap.values.forEach { processMemory -> processMemory.close() }
                    processMemoryMap.clear()
                }
                var latestFocusingGame: Long? = null
                var latestInGameScene = false
                var latestInResultsScene = false
                while (true) {
                    processMemoryMap.iterator().let { iterator ->
                        while (iterator.hasNext()) {
                            val [pid, processMemory] = iterator.next()

                            if (!processMemory.isAlive()) {
                                iterator.remove()
                                processMemory.close()

                                if (latestFocusingGame == pid) {
                                    if (latestInGameScene) {
                                        onGameSceneExited()
                                    }

                                    if (latestInResultsScene) {
                                        onResultsSceneExited()
                                    }
                                }
                            }
                        }
                    }
                    val gamePIDs = listGamesPID()
                    gamePIDs.filterNot {
                        processMemoryMap.keys.contains(it)
                    }.forEach { pid ->
                        val processMemory = ProcessMemory.tryOpen(pid, addressContainer)
                        if (processMemory != null) {
                            processMemoryMap[pid] = processMemory
                        }
                    }

                    val focusingWindowPID = getFocusingWindowPID()
                    processMemoryMap[focusingWindowPID]?.let { processMemory ->
                        when (
                            val result = errorCatching {
                                latestFocusingGame = focusingWindowPID
                                val currentGameScene = processMemory.readGameSceneInstance()
                                when {
                                    !latestInGameScene && currentGameScene != 0L -> {
                                        latestInGameScene = true
                                        onGameSceneEntered()
                                    }

                                    latestInGameScene && currentGameScene == 0L -> {
                                        latestInGameScene = false
                                        onGameSceneExited()
                                    }
                                }

                                val currentResultsScene = processMemory.readResultsSceneInstance()
                                when {
                                    !latestInResultsScene && currentResultsScene != 0L -> {
                                        latestInResultsScene = true
                                        onResultsSceneEntered()
                                    }

                                    latestInResultsScene && currentResultsScene == 0L -> {
                                        latestInResultsScene = false
                                        onResultsSceneExited()
                                    }
                                }
                            }
                        ) {
                            is Result.Success -> Unit
                            is Result.Failure -> {
                                val e = result.error.throwable
                                println("${e::class.simpleName}: ${e.message}")
                                processMemory.close()
                                processMemoryMap.remove(focusingWindowPID)
                            }
                        }
                    }
                    delay(pollInterval)
                }
            }

        }

        LaunchedEffect(Unit) {
            launch(Dispatchers.IO) {
                while (true) {
                    val cursorPos = getCursorPosition()
                    val windowPosX = with(density) {
                        windowState.position.x.toPx().toInt()
                    }
                    val windowPosY = with(density) {
                        windowState.position.y.toPx().toInt()
                    }
                    val windowSizeWidth = with(density) {
                        windowState.size.width.toPx().toInt()
                    }
                    val windowSizeHeight = with(density) {
                        windowState.size.height.toPx().toInt()
                    }
                    val cursorCoveredX = cursorPos?.first in windowPosX..(windowPosX + windowSizeWidth)
                    val cursorCoveredY = cursorPos?.second in windowPosY..(windowPosY + windowSizeHeight)
                    cursorCovered = cursorCoveredX && cursorCoveredY
                    val inResultsSceneVisible = when (currentOnlyDisplayInResultsScene) {
                        true -> inResultsScene
                        else -> true
                    }
                    val newVisible = focusingGame && !playingGame && !cursorCovered && inResultsSceneVisible
                    if (visible != newVisible) {
                        val oldVisible = visible
                        if (!oldVisible) {
                            windowVisible = true
                        }
                        visible = newVisible
                        nucleusWindow.setAlwaysOnTop(true)
                        nucleusWindow.toFront()
                        if (oldVisible) {
                            delay(animationTime.milliseconds)
                            windowVisible = false
                        }
                    }
                    delay(100.milliseconds)
                }
            }
        }

        AnimatedVisibility(
            visible = visible,
            enter = slideInVertically(tween(animationTime)) + fadeIn(tween(animationTime)),
            exit = slideOutVertically(tween(animationTime)) + fadeOut(tween(animationTime)),
        ) {
            FloatingWindow(
                scale = scale,
                username = settingsState.username,
                potential = gameRecordsState.potential.floor(3),
                playResult = playResult,
            )
        }
    }
}
