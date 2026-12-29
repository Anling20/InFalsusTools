package cn.anling.inftool.infrastructure.repository

import com.russhwolf.settings.Settings
import com.russhwolf.settings.boolean
import com.russhwolf.settings.float
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class PotentialOverlayRepository(settings: Settings) {
    private val _changes = MutableSharedFlow<Unit>(
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )
    val changes: SharedFlow<Unit> = _changes.asSharedFlow()

    var scale by settings.float(SCALE, 1.0F)
    var onlyDisplayInResultsScene by settings.boolean(ONLY_DISPLAY_IN_RESULTS_SCENE, false)
    var autoStart by settings.boolean(AUTO_START, false)

    fun notifyChanged() {
        _changes.tryEmit(Unit)
    }

    companion object {
        private const val SCALE = "PotentialWindow.scale"
        private const val ONLY_DISPLAY_IN_RESULTS_SCENE = "PotentialWindow.onlyDisplayInResultsScene"
        private const val AUTO_START = "PotentialWindow.autoStart"
    }
}
