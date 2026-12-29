package cn.anling.inftool.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.rememberWindowState
import cn.anling.inftool.app.model.RenderRequest
import cn.anling.inftool.ui.theme.AppTheme
import dev.nucleusframework.application.DecoratedWindow
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.consumeEach
import kotlinx.coroutines.withContext

@Composable
internal fun Render(renderRequestChannel: Channel<RenderRequest>) {
    DecoratedWindow(
        onCloseRequest = {},
        state = rememberWindowState(size = DpSize(1.dp, 1.dp)),
        resizable = false,
        alwaysOnTop = true,
        undecorated = true,
        hiddenFromDock = true,
        transparent = true,
        clickThrough = true,
    ) {
        var currentRenderRequest by remember { mutableStateOf<RenderRequest?>(null) }
        LaunchedEffect(Unit) {
            withContext(Dispatchers.IO) {
                renderRequestChannel.consumeEach { next ->
                    currentRenderRequest?.finished?.await()
                    currentRenderRequest = next
                }
            }
        }
        Box(modifier = Modifier.alpha(0F)) {
            currentRenderRequest?.let { renderRequest ->
                val graphicsLayer = rememberGraphicsLayer()
                val rendered = remember(renderRequest) { CompletableDeferred<Unit>() }
                Box(
                    modifier = Modifier
                        .wrapContentSize(unbounded = true)
                        .drawWithContent {
                            graphicsLayer.record {
                                this@drawWithContent.drawContent()
                            }
                            drawLayer(graphicsLayer)
                            rendered.complete(Unit)
                        },
                ) {
                    CompositionLocalProvider(LocalDensity provides Density(1F, 1F)) {
                        AppTheme(false) {
                            renderRequest.content()
                        }
                    }
                }

                LaunchedEffect(renderRequest) {
                    rendered.await()
                    withFrameNanos { }
                    val job = renderRequest.onRendered(graphicsLayer.toImageBitmap())
                    job.invokeOnCompletion {
                        renderRequest.finished.complete(Unit)
                        currentRenderRequest = null
                        System.gc()
                    }
                }
            }
        }
    }
}
