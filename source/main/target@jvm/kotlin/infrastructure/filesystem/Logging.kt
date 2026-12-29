package cn.anling.inftool.infrastructure.filesystem

import cn.anling.inftool.infrastructure.platform.getConfigDirectory
import io.github.vinceglb.filekit.atomicMove
import io.github.vinceglb.filekit.createDirectories
import io.github.vinceglb.filekit.div
import io.github.vinceglb.filekit.exists
import io.github.vinceglb.filekit.lastModified
import io.github.vinceglb.filekit.parent
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import java.io.PrintStream

internal suspend fun redirectOutput() {
    val logFile = getConfigDirectory() / "logs/latest.txt"
    val logDirectory = logFile.parent()
    if (logDirectory != null && !logDirectory.exists()) {
        logDirectory.createDirectories()
    }
    if (logFile.exists()) {
        val createdTime = logFile.lastModified().toLocalDateTime(TimeZone.currentSystemDefault()).format(
            LocalDateTime.Format {
                year()
                monthNumber()
                day()
                char('_')
                hour()
                minute()
                second()
            }
        )
        logFile.atomicMove(getConfigDirectory() / "logs/$createdTime.txt")
    }
    val stream = PrintStream(logFile.file.outputStream(), true)
    System.setOut(stream)
    System.setErr(stream)
}
