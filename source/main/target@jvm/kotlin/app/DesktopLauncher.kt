package cn.anling.inftool.app

import java.awt.Desktop
import java.io.File
import java.net.URI

object DesktopLauncher {
    fun launchBrowser(uri: URI) {
        Desktop.getDesktop().browse(uri)
    }

    fun launchBrowser(uri: String) {
        Desktop.getDesktop().browse(URI(uri))
    }

    fun openFile(file: File) {
        Desktop.getDesktop().open(file)
    }
}
