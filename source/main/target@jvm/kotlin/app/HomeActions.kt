package cn.anling.inftool.app

import androidx.compose.material3.SnackbarHostState
import cn.anling.inftool.core.model.ProcessedDiveRecord
import cn.anling.inftool.app.model.UpdateInfo
import cn.anling.inftool.infrastructure.platform.getConfigDirectory
import cn.anling.inftool.infrastructure.filesystem.PlayExport
import cn.anling.inftool.lib.core.Result
import cn.anling.inftool.core.i18n.LocalizationContext
import dev.nucleusframework.taskbarprogress.tao.TaoTaskbarProgressScope
import dev.nucleusframework.updater.NucleusUpdater
import kotlinx.coroutines.CoroutineScope

object HomeActions {
    suspend fun uploadPlayData(username: String, highScores: List<ProcessedDiveRecord>) {
        when (val result = PlayExport.export(username, highScores)) {
            is Result.Success -> DesktopLauncher.launchBrowser("https://f.kdocs.cn/g/y4CL2PIS")
            is Result.Failure -> result.error.throwable.printStackTrace()
        }
    }

    context(_: LocalizationContext)
    suspend fun checkUpdate(
        scope: CoroutineScope,
        updater: NucleusUpdater,
        onChangeUpdateInfo: (UpdateInfo?) -> Unit,
        snackbarHostState: SnackbarHostState,
        taskbar: TaoTaskbarProgressScope?,
    ) {
        checkForUpdates(
            scope = scope,
            updater = updater,
            onChangeUpdateInfo = onChangeUpdateInfo,
            snackbarHostState = snackbarHostState,
            taskbar = taskbar,
        )
    }

    fun openRelease() {
        DesktopLauncher.launchBrowser("https://github.com/Anling20/InFalsusTools/releases")
    }

    fun openDataFolder() {
        DesktopLauncher.openFile(getConfigDirectory().file)
    }

    fun openGitHub() {
        DesktopLauncher.launchBrowser("https://github.com/Anling20/InFalsusTools")
    }
}
