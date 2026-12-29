package cn.anling.inftool.infrastructure.repository

import com.russhwolf.settings.Settings
import com.russhwolf.settings.boolean
import com.russhwolf.settings.int
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class PotentialImageRepository(settings: Settings) {
    private val _changes = MutableSharedFlow<Unit>(
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )
    val changes: SharedFlow<Unit> = _changes.asSharedFlow()

    var quality by settings.int(QUALITY, 100)
    var useNeoCard by settings.boolean(USE_NEO_CARD, true)

    fun notifyChanged() {
        _changes.tryEmit(Unit)
    }

    companion object {
        private const val QUALITY = "PotentialImage.quality"
        private const val USE_NEO_CARD = "PotentialImage.useNeoCard"
    }
}
