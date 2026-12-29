package cn.anling.inftool.infrastructure.filesystem

import cn.anling.inftool.lib.core.Result
import cn.anling.inftool.lib.core.errorCatching
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.readBytes
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

suspend fun PlatformFile.readBytesWhenAvailable(): ByteArray {
    while (true) {
        when (val result = errorCatching { readBytes() }) {
            is Result.Success -> return result.value
            is Result.Failure -> Unit
        }
        delay(50.milliseconds)
    }
}
