package cn.anling.inftool.infrastructure.repository

import com.russhwolf.settings.Settings
import com.russhwolf.settings.boolean
import com.russhwolf.settings.double
import com.russhwolf.settings.int
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

class AchievementsImageRepository(settings: Settings) {
    private val _changes = MutableSharedFlow<Unit>(
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )
    val changes: SharedFlow<Unit> = _changes.asSharedFlow()

    var quality by settings.int(QUALITY, 100)
    var minLevelLimit by settings.double(MIN_LEVEL_LIMIT, 1.0)
    var maxLevelLimit by settings.double(MAX_LEVEL_LIMIT, 15.0)
    var minDifficultSelect by settings.boolean(MIN_DIFFICULT_SELECT, true)
    var evoDifficultSelect by settings.boolean(EVO_DIFFICULT_SELECT, true)
    var ultDifficultSelect by settings.boolean(ULT_DIFFICULT_SELECT, true)
    var fbdDifficultSelect by settings.boolean(FBD_DIFFICULT_SELECT, true)
    var useNeoCard by settings.boolean(USE_NEO_CARD, true)

    fun notifyChanged() {
        _changes.tryEmit(Unit)
    }

    companion object {
        private const val QUALITY = "AchievementsImage.quality"
        private const val MIN_LEVEL_LIMIT = "AchievementsImage.minLevelLimit"
        private const val MAX_LEVEL_LIMIT = "AchievementsImage.maxLevelLimit"
        private const val MIN_DIFFICULT_SELECT = "AchievementsImage.minDifficultSelect"
        private const val EVO_DIFFICULT_SELECT = "AchievementsImage.evoDifficultSelect"
        private const val ULT_DIFFICULT_SELECT = "AchievementsImage.ultDifficultSelect"
        private const val FBD_DIFFICULT_SELECT = "AchievementsImage.fbdDifficultSelect"
        private const val USE_NEO_CARD = "AchievementsImage.useNeoCard"
    }
}
