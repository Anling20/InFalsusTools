package cn.anling.inftool.ui.util

import androidx.compose.foundation.HorizontalScrollbar
import androidx.compose.foundation.VerticalScrollbar
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.rememberScrollbarAdapter
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.isShiftPressed
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.pointer.*
import androidx.compose.ui.layout.Layout
import cn.anling.inftool.core.util.and
import kotlinx.coroutines.launch

@Composable
fun ZoomableScrollBox(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val scope = rememberCoroutineScope()
    var scale by remember { mutableFloatStateOf(1.0F) }
    var ctrlPressed by remember { mutableStateOf(false) }
    var shiftPressed by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
    val horizontalScrollState = rememberScrollState()
    val verticalScrollState = rememberScrollState()
    Box(
        modifier = modifier
            .fillMaxSize()
            .focusRequester(focusRequester)
            .onFocusChanged {
                if (!it.isFocused) {
                    ctrlPressed = false
                    shiftPressed = false
                }
            }
            .onPreviewKeyEvent { keyEvent ->
                ctrlPressed = keyEvent.isCtrlPressed
                shiftPressed = keyEvent.isShiftPressed
                false
            }
            .focusable()
            .pointerInput(Unit) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent(PointerEventPass.Initial)
                        when (event.type) {
                            PointerEventType.Scroll -> {
                                val scrollDelta = event.changes.firstOrNull()?.scrollDelta ?: continue
                                if (scrollDelta.x == 0F && scrollDelta.y == 0F) {
                                    continue
                                }
                                when {
                                    event.keyboardModifiers.isCtrlPressed || ctrlPressed -> {
                                        val delta = scrollDelta.y.takeIf { it != 0F } ?: scrollDelta.x
                                        scale = when {
                                            delta < 0F -> (scale + 0.05F).coerceAtMost(4.00F)
                                            else -> (scale - 0.05F).coerceAtLeast(0.25F)
                                        }
                                        event.changes.forEach { it.consume() }
                                    }

                                    event.keyboardModifiers.isShiftPressed || shiftPressed -> {
                                        val delta = scrollDelta.x.takeIf { it != 0F } ?: scrollDelta.y
                                        scope.launch {
                                            horizontalScrollState.animateScrollBy(delta * 200F)
                                        }
                                        event.changes.forEach { it.consume() }
                                    }
                                }
                            }

                            PointerEventType.ScaleChange -> {
                                val zoom = event.changes.firstOrNull()?.scaleFactor ?: 1F
                                if (zoom != 1F) {
                                    scale = (scale * zoom).coerceIn(0.25F, 4.00F)
                                    event.changes.forEach { it.consume() }
                                }
                            }

                            else -> Unit
                        }
                    }
                }
            },
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            val event = awaitPointerEvent(PointerEventPass.Initial)
                            val change = event.changes.firstOrNull() ?: continue
                            if (event.type != PointerEventType.Move) {
                                continue
                            }
                            val positionChange = change.positionChange()
                            if (
                                and(
                                    change.type == PointerType.Touch,
                                    event.keyboardModifiers.isCtrlPressed || ctrlPressed,
                                    positionChange.x != 0F,
                                    positionChange.y == 0F,
                                )
                            ) {
                                val delta = positionChange.x
                                when {
                                    delta > 0 -> scale = (scale - 0.05F).coerceAtLeast(0.25F)
                                    delta < 0 -> scale = (scale + 0.05F).coerceAtMost(4.00F)
                                }
                            }
                        }
                    }
                }
                .horizontalScroll(horizontalScrollState)
                .verticalScroll(verticalScrollState),
        ) {
            Layout(
                content = content,
            ) { measurables, constraints ->
                val measured = measurables[0].measure(constraints.copy())

                layout((measured.width * scale).toInt(), (measured.height * scale).toInt()) {
                    measured.placeWithLayer(0, 0) {
                        scaleX = scale
                        scaleY = scale
                        transformOrigin = TransformOrigin(0F, 0F)
                    }
                }
            }
        }
        HorizontalScrollbar(
            adapter = rememberScrollbarAdapter(horizontalScrollState),
            modifier = Modifier
                .align(Alignment.BottomCenter),
        )
        VerticalScrollbar(
            adapter = rememberScrollbarAdapter(verticalScrollState),
            modifier = Modifier
                .align(Alignment.CenterEnd),
        )
    }
}
