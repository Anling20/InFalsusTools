package cn.anling.inftool.ui.util

import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.input.key.*

fun Modifier.unfocusOnPressEnter(focusManager: FocusManager): Modifier =
    onKeyEvent { event ->
        when (event.type == KeyEventType.KeyUp && (event.key == Key.Enter || event.key == Key.NumPadEnter)) {
            true -> {
                focusManager.clearFocus()
                true
            }

            else -> false
        }
    }
