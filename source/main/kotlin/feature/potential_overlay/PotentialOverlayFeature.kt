package cn.anling.inftool.feature.potential_overlay

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.ui.util.unfocusOnPressEnter

@Composable
context(_: LocalizationContext)
fun PotentialOverlayFeature(
    state: PotentialOverlayState,
    started: Boolean,
    onSwitchStarted: () -> Unit,
) {
    val uiState by state.uiState.collectAsState()
    Content(
        uiState = uiState,
        onScaleChanged = state::onScaleChanged,
        onOnlyDisplayInResultsSceneChanged = state::onOnlyDisplayInResultsSceneChanged,
        onAutoStartChanged = state::onAutoStartChanged,
        started = started,
        onSwitchStarted = onSwitchStarted,
    )
}

@Composable
context(_: LocalizationContext)
private fun Content(
    uiState: PotentialOverlayUiState,
    onScaleChanged: (Float) -> Unit,
    onOnlyDisplayInResultsSceneChanged: (Boolean) -> Unit,
    onAutoStartChanged: (Boolean) -> Unit,
    started: Boolean,
    onSwitchStarted: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .weight(1.0F)
                .fillMaxWidth(),
        ) {
            val state = rememberTextFieldState(uiState.scale.toString())
            TextField(
                state = state,
                label = { Text(i18n("module.potential_window.scale")) },
                lineLimits = TextFieldLineLimits.SingleLine,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = TextFieldDefaults.colors().focusedContainerColor.copy(alpha = 0.6F),
                    unfocusedContainerColor = TextFieldDefaults.colors().unfocusedContainerColor.copy(alpha = 0.6F),
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .unfocusOnPressEnter(focusManager)
                    .onFocusChanged { focusState ->
                        if (!focusState.isFocused) {
                            val value = state.text.toString().toFloatOrNull()?.let {
                                when (it > 0) {
                                    true -> it
                                    else -> null
                                }
                            }
                            when (value) {
                                null -> state.edit { replace(0, length, uiState.scale.toString()) }
                                else -> onScaleChanged(value)
                            }
                        }
                    },
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = i18n("module.potential_window.only_display_in_results_scene"),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Checkbox(
                    checked = uiState.onlyDisplayInResultsScene,
                    onCheckedChange = onOnlyDisplayInResultsSceneChanged,
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = i18n("module.potential_window.auto_start"),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Checkbox(
                    checked = uiState.autoStart,
                    onCheckedChange = onAutoStartChanged,
                )
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.End,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(160.dp, 64.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6F))
                    .clickable(onClick = onSwitchStarted),
            ) {
                AnimatedContent(started) {
                    Text(
                        text = when (started) {
                            true -> i18n("module.potential_window.stop")
                            else -> i18n("module.potential_window.start")
                        },
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 24.sp,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}
