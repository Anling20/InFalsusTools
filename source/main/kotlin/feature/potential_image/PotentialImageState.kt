package cn.anling.inftool.feature.potential_image

import cn.anling.inftool.infrastructure.repository.PotentialImageRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PotentialImageUiState(
    val quality: Int,
    val useNeoCard: Boolean,
)

class PotentialImageState(
    private val repository: PotentialImageRepository,
    scope: CoroutineScope,
) {
    val uiState: StateFlow<PotentialImageUiState>
        field = MutableStateFlow(snapshot())

    init {
        scope.launch {
            repository.changes.collect { refresh() }
        }
    }

    fun onQualityChanged(quality: Int) = mutate { repository.quality = quality }

    fun onUseNeoCardChanged(useNeoCard: Boolean) = mutate { repository.useNeoCard = useNeoCard }

    fun refresh() = uiState.update { snapshot() }

    private fun mutate(persist: () -> Unit) {
        persist()
        repository.notifyChanged()
        uiState.update { snapshot() }
    }

    private fun snapshot() = PotentialImageUiState(
        quality = repository.quality,
        useNeoCard = repository.useNeoCard,
    )
}
