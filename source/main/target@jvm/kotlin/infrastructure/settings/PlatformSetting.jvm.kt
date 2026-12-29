package cn.anling.inftool.infrastructure.settings

import cn.anling.inftool.infrastructure.platform.getConfigDirectory
import com.russhwolf.settings.PropertiesSettings
import com.russhwolf.settings.Settings
import io.github.vinceglb.filekit.createDirectories
import io.github.vinceglb.filekit.div
import io.github.vinceglb.filekit.exists
import io.github.vinceglb.filekit.parent
import java.nio.file.Files
import java.util.*

private val propertiesFile = getConfigDirectory() / "config.properties"

actual fun createPlatformSettings(): Settings = PropertiesSettings(
    delegate = Properties().apply {
        if (propertiesFile.exists()) {
            Files.newInputStream(propertiesFile.file.toPath()).use(::load)
        }
    },
    onModify = { properties ->
        if (!propertiesFile.exists()) {
            val directory = propertiesFile.parent()
            if (directory != null && !directory.exists()) {
                directory.createDirectories()
            }
            propertiesFile.file.createNewFile()
        }
        properties.store(propertiesFile.file.outputStream(), null)
    }
)
