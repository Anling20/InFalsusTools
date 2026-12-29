package cn.anling.inftool.app

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute : NavKey {
    val order: Int
        get() = when (this) {
            Home -> 0
            is Module -> when (child) {
                ModuleDestination.PotentialOverlay -> 1
                ModuleDestination.PotentialImage -> 2
                ModuleDestination.AchievementsImage -> 3
                ModuleDestination.PlayHistories -> 4
                ModuleDestination.Ranking -> 5
                ModuleDestination.DataSummary -> 6
                ModuleDestination.InputDisplay -> 7
                ModuleDestination.GameTweak -> 8
            }

            Terminal -> 9
            Setting -> 10
            More -> 11
        }

    @Serializable
    value object Home : AppRoute

    @Serializable
    value class Module(val child: ModuleDestination) : AppRoute

    @Serializable
    value object Terminal : AppRoute

    @Serializable
    value object Setting : AppRoute

    @Serializable
    value object More : AppRoute

    companion object {
        const val ORDER_KEY = "AppRoute_Order"
    }
}

@Serializable
sealed interface ModuleDestination {
    @Serializable
    value object PotentialOverlay : ModuleDestination

    @Serializable
    value object PotentialImage : ModuleDestination

    @Serializable
    value object AchievementsImage : ModuleDestination

    @Serializable
    value object PlayHistories : ModuleDestination

    @Serializable
    value object Ranking : ModuleDestination

    @Serializable
    value object DataSummary : ModuleDestination

    @Serializable
    value object InputDisplay : ModuleDestination

    @Serializable
    value object GameTweak : ModuleDestination
}
