package cn.anling.inftool.app

import androidx.compose.material3.SnackbarHostState
import cn.anling.inftool.app.model.UpdateInfo
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import dev.nucleusframework.taskbarprogress.tao.TaoTaskbarProgressScope
import dev.nucleusframework.updater.NucleusUpdater
import dev.nucleusframework.updater.UpdateResult
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlinx.datetime.toLocalDateTime
import java.io.File
import java.text.DecimalFormat
import kotlin.time.Instant

context(_: LocalizationContext)
internal suspend fun checkForUpdates(
    scope: CoroutineScope,
    updater: NucleusUpdater,
    onChangeUpdateInfo: (UpdateInfo?) -> Unit,
    snackbarHostState: SnackbarHostState,
    taskbar: TaoTaskbarProgressScope?,
) = when (val result = updater.checkForUpdates()) {
    is UpdateResult.Available -> {
        println("Update available: ${result.info.version}, currentFile: ${result.info.currentFile}")
        onChangeUpdateInfo(
            UpdateInfo.Update(
                version = "v" + result.info.version,
                size = DecimalFormat("0.00 MiB")
                    .format(result.info.currentFile.size / 1024.0 / 1024.0),
                time = Instant
                    .parse(result.info.releaseDate)
                    .toLocalDateTime(TimeZone.currentSystemDefault())
                    .format(
                        LocalDateTime.Format {
                            year()
                            char('-')
                            monthNumber()
                            char('-')
                            day()
                            char(' ')
                            hour()
                            char(':')
                            minute()
                            char(':')
                            second()
                        }
                    ),
                onUpdate = {
                    scope.launch {
                        println("Update started")
                        taskbar?.showProgress(0.0)
                        var downloadingInfo: UpdateInfo.Downloading? = null
                        var installer: File? = null
                        updater.downloadUpdate(result.info).collect { progress ->
                            if (downloadingInfo == null) {
                                downloadingInfo = UpdateInfo.Downloading(
                                    total = DecimalFormat("0.00 MiB")
                                        .format(progress.totalBytes / 1024.0 / 1024.0),
                                    onCancel = {
                                        this.cancel()
                                        onChangeUpdateInfo(null)
                                    },
                                )
                                onChangeUpdateInfo(downloadingInfo)
                            }
                            println("Update downloading: $progress")
                            taskbar?.setProgress(progress.percent)
                            downloadingInfo.downloaded = DecimalFormat("0.00 MiB")
                                .format(progress.bytesDownloaded / 1024.0 / 1024.0)
                            downloadingInfo.percent = progress.percent.toFloat()
                            progress.file?.let { installer = it }
                        }
                        taskbar?.hideProgress()
                        installer?.let(updater::installAndRestart)
                    }
                },
                onCancel = {
                    println("Update canceled")
                    taskbar?.hideProgress()
                    onChangeUpdateInfo(null)
                },
            )
        )
    }

    UpdateResult.NotAvailable -> println("Update not available")
    is UpdateResult.Error -> scope.launch {
        println("Update error: ${result.exception.message}")
        result.exception.printStackTrace()
        snackbarHostState.showSnackbar("${i18n("update.snackbar.update_error")}: ${result.exception.message}")
    }
}
