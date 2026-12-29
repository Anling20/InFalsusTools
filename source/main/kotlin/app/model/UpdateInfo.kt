package cn.anling.inftool.app.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

sealed class UpdateInfo {
    abstract val onCancel: () -> Unit

    data class Update(
        val version: String,
        val time: String,
        val size: String,
        val onUpdate: () -> Unit,
        override val onCancel: () -> Unit,
    ) : UpdateInfo()

    data class Downloading(
        val total: String,
        override val onCancel: () -> Unit,
    ) : UpdateInfo() {
        var downloaded by mutableStateOf("0.00 MiB")
        var percent by mutableStateOf(0f)
    }
}
