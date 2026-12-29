package cn.anling.inftool.app

import androidx.compose.runtime.LaunchedEffect
import cn.anling.inftool.infrastructure.filesystem.redirectOutput
import cn.anling.inftool.infrastructure.repository.CatalogLoadState
import dev.nucleusframework.application.nucleusApplication
import io.github.vinceglb.filekit.FileKit
import kotlinx.coroutines.launch

suspend fun main(args: Array<String>) {
    redirectOutput()
    FileKit.init("cn.anling.inftool")

    val (graph, updater) = createJvmAppGraph()
    val (appShellState) = graph.appState

    nucleusApplication(args) {
        LaunchedEffect(Unit) {
            launch {
                appShellState.snackbarHostState.showSnackbar("数据更新中...")
            }
            graph.settingsState.refreshCatalog()
            when (val state = graph.settingsState.catalogLoadState.value) {
                CatalogLoadState.Success -> {
                    graph.gameRecordsState.update(
                        saveFile = graph.settingsState.saveFile,
                        algorithm = graph.settingsState.potentialAlgorithm,
                        constantTable = graph.settingsState.constantTable,
                    )
                    appShellState.snackbarHostState.showSnackbar("数据更新完成")
                }

                is CatalogLoadState.Failure -> {
                    val throwable = state.error.throwable
                    throwable.printStackTrace()
                    appShellState.snackbarHostState.showSnackbar("数据更新失败: ${throwable.message}")
                }

                CatalogLoadState.Idle,
                CatalogLoadState.Loading -> Unit
            }
        }
        context(graph.appState, graph.gameRecordsState, graph.localizationContext) {
            AppShell(
                updater = updater,
                potentialOverlayRepository = graph.potentialOverlayRepository,
                potentialImageRepository = graph.potentialImageRepository,
                achievementsImageRepository = graph.achievementsImageRepository,
            )
            windowCoordinator(
                potentialOverlayRepository = graph.potentialOverlayRepository,
                potentialImageRepository = graph.potentialImageRepository,
                achievementsImageRepository = graph.achievementsImageRepository,
            )
            Render(appShellState.renderRequestChannel)
        }
    }
}
