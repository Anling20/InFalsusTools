package cn.anling.inftool.feature.play_histories

import cn.anling.inftool.core.i18n.LocalizationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class PlayHistoriesUiState(
    val query: String = "",
)

class PlayHistoriesState {
    val uiState: StateFlow<PlayHistoriesUiState>
        field = MutableStateFlow(PlayHistoriesUiState())

    context(_: LocalizationContext)
    fun onQueryChanged(query: String) = uiState.update { state ->
        state.copy(query = query)
    }
}
