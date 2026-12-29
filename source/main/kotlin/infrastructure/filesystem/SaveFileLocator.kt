package cn.anling.inftool.infrastructure.filesystem

import io.github.vinceglb.filekit.PlatformFile

expect fun locateInitialSaveFile(): PlatformFile
