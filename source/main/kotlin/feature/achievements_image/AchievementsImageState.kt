package cn.anling.inftool.feature.achievements_image

import cn.anling.inftool.infrastructure.repository.AchievementsImageRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AchievementsImageUiState(
    val quality: Int,
    val minLevelLimit: Double,
    val maxLevelLimit: Double,
    val minDifficultSelect: Boolean,
    val evoDifficultSelect: Boolean,
    val ultDifficultSelect: Boolean,
    val fbdDifficultSelect: Boolean,
    val useNeoCard: Boolean,
)

class AchievementsImageState(
    private val repository: AchievementsImageRepository,
    scope: CoroutineScope,
) {
    val uiState: StateFlow<AchievementsImageUiState>
        field = MutableStateFlow(snapshot())

    init {
        scope.launch {
            repository.changes.collect { refresh() }
        }
    }

    fun onQualityChanged(quality: Int) = mutate { repository.quality = quality }

    fun onMinLevelLimitChanged(minLevelLimit: Double) = mutate { repository.minLevelLimit = minLevelLimit }

    fun onMaxLevelLimitChanged(maxLevelLimit: Double) = mutate { repository.maxLevelLimit = maxLevelLimit }

    fun onMinDifficultSelectChanged(minDifficultSelect: Boolean) =
        mutate { repository.minDifficultSelect = minDifficultSelect }

    fun onEvoDifficultSelectChanged(evoDifficultSelect: Boolean) =
        mutate { repository.evoDifficultSelect = evoDifficultSelect }

    fun onUltDifficultSelectChanged(ultDifficultSelect: Boolean) =
        mutate { repository.ultDifficultSelect = ultDifficultSelect }

    fun onFbdDifficultSelectChanged(fbdDifficultSelect: Boolean) =
        mutate { repository.fbdDifficultSelect = fbdDifficultSelect }

    fun onUseNeoCardChanged(useNeoCard: Boolean) = mutate { repository.useNeoCard = useNeoCard }

    fun refresh() = uiState.update { snapshot() }

    private fun mutate(persist: () -> Unit) {
        persist()
        repository.notifyChanged()
        uiState.update { snapshot() }
    }

    private fun snapshot() = AchievementsImageUiState(
        quality = repository.quality,
        minLevelLimit = repository.minLevelLimit,
        maxLevelLimit = repository.maxLevelLimit,
        minDifficultSelect = repository.minDifficultSelect,
        evoDifficultSelect = repository.evoDifficultSelect,
        ultDifficultSelect = repository.ultDifficultSelect,
        fbdDifficultSelect = repository.fbdDifficultSelect,
        useNeoCard = repository.useNeoCard,
    )
}
