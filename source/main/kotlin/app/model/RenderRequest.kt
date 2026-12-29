package cn.anling.inftool.app.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.ImageBitmap
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Job

data class RenderRequest(
    val onRendered: suspend (ImageBitmap) -> Job,
    val content: @Composable () -> Unit,
) {
    val finished: CompletableDeferred<Unit> = CompletableDeferred()
}
