package cn.anling.inftool.state

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class AppState(
    val appShellState: AppShellState,
    val settingsState: SettingsState,
    startedPotentialWindow: Boolean,
) {
    var startedPotentialWindow by mutableStateOf(startedPotentialWindow)
    var displayingB30Preview by mutableStateOf(false)
    var displayingAchievementsPreview by mutableStateOf(false)
}
