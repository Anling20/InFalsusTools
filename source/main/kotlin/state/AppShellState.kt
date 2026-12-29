package cn.anling.inftool.state

import androidx.compose.material3.SnackbarHostState
import cn.anling.inftool.app.model.RenderRequest
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class AppShellUiState(
    val waiting: Boolean = false,
)

class AppShellState {
    val uiState: StateFlow<AppShellUiState>
        field = MutableStateFlow(AppShellUiState())

    val snackbarHostState = SnackbarHostState()
    var renderRequestChannel = Channel<RenderRequest>()

    fun onWaitingChanged(waiting: Boolean) = uiState.update { state ->
        state.copy(waiting = waiting)
    }
}
