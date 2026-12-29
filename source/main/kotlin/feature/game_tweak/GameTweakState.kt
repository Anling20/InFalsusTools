package cn.anling.inftool.feature.game_tweak

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class GameTweakUiState

class GameTweakState {
    val uiState: StateFlow<GameTweakUiState>
        field = MutableStateFlow(GameTweakUiState())
}
