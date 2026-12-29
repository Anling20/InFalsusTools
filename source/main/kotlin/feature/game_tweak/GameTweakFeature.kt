package cn.anling.inftool.feature.game_tweak

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun GameTweakFeature(
    state: GameTweakState,
) {
    val uiState by state.uiState.collectAsState()
    Content(
        uiState = uiState,
    )
}

@Composable
private fun Content(
    uiState: GameTweakUiState,
) {

}
