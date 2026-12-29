package cn.anling.inftool.feature.more

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class MoreUiState(
    val version: String,
    val channel: String,
)

class MoreState(
    version: String,
    channel: String,
) {
    val uiState: StateFlow<MoreUiState>
        field = MutableStateFlow(MoreUiState(version, channel))

    fun onVersionChanged(version: String) = uiState.update { state ->
        state.copy(version = version)
    }

    fun onChannelChanged(channel: String) = uiState.update { state ->
        state.copy(channel = channel)
    }
}
