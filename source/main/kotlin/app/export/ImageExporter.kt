package cn.anling.inftool.app.export

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.Clipboard
import androidx.compose.ui.platform.LocalClipboard
import cn.anling.inftool.app.model.RenderRequest
import cn.anling.inftool.infrastructure.platform.makeImageClipEntry
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.core.parser.ImageGenerationType
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.ImageFormat
import io.github.vinceglb.filekit.absolutePath
import io.github.vinceglb.filekit.dialogs.compose.util.encodeToByteArray
import io.github.vinceglb.filekit.dialogs.openFileSaver
import io.github.vinceglb.filekit.write
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.withContext

@Composable
fun rememberImageExporter(
    renderRequestChannel: Channel<RenderRequest>,
    snackbarHostState: SnackbarHostState,
    onWaitingChanged: (Boolean) -> Unit,
): ImageExporter {
    val scope = rememberCoroutineScope()
    val lock = remember { Mutex() }
    val clipboard = LocalClipboard.current
    return remember(scope, lock, clipboard, renderRequestChannel, snackbarHostState, onWaitingChanged) {
        ImageExporter(
            scope = scope,
            lock = lock,
            clipboard = clipboard,
            renderRequestChannel = renderRequestChannel,
            snackbarHostState = snackbarHostState,
            onWaitingChanged = onWaitingChanged,
        )
    }
}

class ImageExporter(
    private val scope: CoroutineScope,
    private val lock: Mutex,
    private val clipboard: Clipboard,
    private val renderRequestChannel: Channel<RenderRequest>,
    private val snackbarHostState: SnackbarHostState,
    private val onWaitingChanged: (Boolean) -> Unit,
) {
    context(_: LocalizationContext)
    fun <T> export(
        type: ImageGenerationType,
        suggestedName: String,
        quality: Int,
        fileMessageKey: String,
        clipboardMessageKey: String,
        prepare: () -> T,
        content: @Composable (T) -> Unit,
    ) {
        if (!lock.tryLock()) return
        scope.launch(Dispatchers.IO) {
            try {
                onWaitingChanged(true)
                val prepared = prepare()
                renderRequestChannel.send(
                    RenderRequest(
                        onRendered = { imageBitmap ->
                            scope.launch(Dispatchers.IO) {
                                try {
                                    when (type) {
                                        ImageGenerationType.File -> FileKit.openFileSaver(
                                            suggestedName = suggestedName,
                                            defaultExtension = ".jpg",
                                            allowedExtensions = setOf(
                                                ".jpg",
                                                ".jpeg"
                                            ),
                                        )?.let { file ->
                                            val byteArray =
                                                imageBitmap.encodeToByteArray(
                                                    format = ImageFormat.JPEG,
                                                    quality = quality,
                                                )
                                            file.write(byteArray)
                                            println("$suggestedName generated to ${file.absolutePath()}")
                                            scope.launch(Dispatchers.IO) {
                                                snackbarHostState.showSnackbar(
                                                    i18n(fileMessageKey)
                                                )
                                            }
                                        }

                                        ImageGenerationType.Clipboard -> {
                                            val entry = makeImageClipEntry(
                                                imageBitmap
                                            )
                                            withContext(Dispatchers.Main) {
                                                clipboard.setClipEntry(entry)
                                            }
                                            println("$suggestedName generated to clipboard")
                                            scope.launch(Dispatchers.IO) {
                                                snackbarHostState.showSnackbar(
                                                    i18n(clipboardMessageKey)
                                                )
                                            }
                                        }
                                    }
                                } catch (e: Throwable) {
                                    if (e is CancellationException) {
                                        ensureActive()
                                    }
                                    println("Error: ${e.message}")
                                    e.printStackTrace()
                                } finally {
                                    onWaitingChanged(false)
                                }
                            }
                        },
                    ) {
                        content(prepared)
                    }
                )
            } catch (e: Throwable) {
                if (e is CancellationException) {
                    ensureActive()
                }
                println("Error: ${e.message}")
                e.printStackTrace()
                onWaitingChanged(false)
            } finally {
                lock.unlock()
            }
        }
    }
}
