package cn.anling.inftool.infrastructure.filesystem

import io.github.vinceglb.filekit.PlatformFile
import java.nio.file.Files
import java.nio.file.Path

actual fun locateInitialSaveFile(): PlatformFile {
    val root = Path.of(System.getProperty("user.home"), "AppData", "LocalLow", "lowiro", "infalsus")
    val path = Files.list(root).use { steamIdDirs ->
        steamIdDirs
            .filter { Files.isDirectory(it) }
            .map { it.resolve("release/savestate_V6.sav") }
            .filter { Files.isRegularFile(it) }
            .toList()
            .first()
    }
    return PlatformFile(path.toFile())
}
