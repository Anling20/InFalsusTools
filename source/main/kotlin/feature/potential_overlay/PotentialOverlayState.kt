package cn.anling.inftool.feature.potential_overlay

import cn.anling.inftool.infrastructure.repository.PotentialOverlayRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PotentialOverlayUiState(
    val scale: Float,
    val onlyDisplayInResultsScene: Boolean,
    val autoStart: Boolean,
)

class PotentialOverlayState(
    private val repository: PotentialOverlayRepository,
    scope: CoroutineScope,
) {
    val uiState: StateFlow<PotentialOverlayUiState>
        field = MutableStateFlow(snapshot())

    init {
        scope.launch {
            repository.changes.collect { refresh() }
        }
    }

    fun onScaleChanged(scale: Float) = mutate { repository.scale = scale }

    fun onOnlyDisplayInResultsSceneChanged(onlyDisplayInResultsScene: Boolean) =
        mutate { repository.onlyDisplayInResultsScene = onlyDisplayInResultsScene }

    fun onAutoStartChanged(autoStart: Boolean) = mutate { repository.autoStart = autoStart }

    fun refresh() = uiState.update { snapshot() }

    private fun mutate(persist: () -> Unit) {
        persist()
        repository.notifyChanged()
        uiState.update { snapshot() }
    }

    private fun snapshot() = PotentialOverlayUiState(
        scale = repository.scale,
        onlyDisplayInResultsScene = repository.onlyDisplayInResultsScene,
        autoStart = repository.autoStart,
    )
}
