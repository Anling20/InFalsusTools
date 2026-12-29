package cn.anling.inftool.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.anling.infalsustools.generated.resources.*
import cn.anling.inftool.app.AppRoute
import cn.anling.inftool.app.ModuleDestination
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.material3.Material3
import org.jetbrains.compose.resources.painterResource

@Composable
fun HomeSideBarContent(
    hazeState: HazeState,
    appRoute: AppRoute,
    onAppRouteChanged: (AppRoute) -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .hazeBlur(
                input = HazeInput.Sources(hazeState),
                style = HazeBlurStyle.Material3 {
                    blurRadius(8.dp)
                }
            )
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6F))
            .padding(horizontal = 16.dp, vertical = 24.dp),
    ) {
        Icon(
            painter = painterResource(Res.drawable.home),
            contentDescription = null,
            tint = animateColorAsState(
                when (appRoute == AppRoute.Home) {
                    true -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurface
                }
            ).value,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable { onAppRouteChanged(AppRoute.Home) },
        )
        Icon(
            painter = painterResource(Res.drawable.module),
            contentDescription = null,
            tint = animateColorAsState(
                when (appRoute is AppRoute.Module) {
                    true -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurface
                }
            ).value,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable { onAppRouteChanged(AppRoute.Module(ModuleDestination.PotentialOverlay)) },
        )
        Icon(
            painter = painterResource(Res.drawable.terminal),
            contentDescription = null,
            tint = animateColorAsState(
                when (appRoute is AppRoute.Terminal) {
                    true -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurface
                }
            ).value,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable { onAppRouteChanged(AppRoute.Terminal) },
        )
        Icon(
            painter = painterResource(Res.drawable.setting),
            contentDescription = null,
            tint = animateColorAsState(
                when (appRoute == AppRoute.Setting) {
                    true -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurface
                }
            ).value,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable { onAppRouteChanged(AppRoute.Setting) },
        )
        Icon(
            painter = painterResource(Res.drawable.more),
            contentDescription = null,
            tint = animateColorAsState(
                when (appRoute == AppRoute.More) {
                    true -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurface
                }
            ).value,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable { onAppRouteChanged(AppRoute.More) },
        )
    }
}

@Composable
context(_: LocalizationContext)
fun ModuleSideBarContent(
    hazeState: HazeState,
    onBack: () -> Unit,
    destination: ModuleDestination,
    onDestinationChanged: (ModuleDestination) -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .hazeBlur(
                input = HazeInput.Sources(hazeState),
                style = HazeBlurStyle.Material3 {
                    blurRadius(8.dp)
                }
            )
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6F))
            .padding(16.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = onBack),
        ) {
            Icon(
                painter = painterResource(Res.drawable.back),
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(24.dp),
            )
            Text(
                text = i18n("sidebar.module.back"),
                color = MaterialTheme.colorScheme.outline,
                fontSize = 14.sp,
            )
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            val potentialOverlaySource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.potential_overlay"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.PotentialOverlay || potentialOverlaySource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = potentialOverlaySource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.PotentialOverlay) },
                ),
            )
            val potentialImageSource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.potential_image"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.PotentialImage || potentialImageSource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = potentialImageSource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.PotentialImage) },
                ),
            )
            val achievementsImageSource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.achievements_image"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.AchievementsImage || achievementsImageSource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = achievementsImageSource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.AchievementsImage) },
                ),
            )
            val playHistoriesSource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.play_histories"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.PlayHistories || playHistoriesSource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = playHistoriesSource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.PlayHistories) },
                ),
            )
            val rankingSource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.ranking"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.Ranking || rankingSource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = rankingSource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.Ranking) },
                ),
            )
            val dataSummarySource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.data_summary"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.DataSummary || dataSummarySource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = dataSummarySource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.DataSummary) },
                ),
            )
            val inputDisplaySource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.input_display"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.InputDisplay || inputDisplaySource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = inputDisplaySource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.InputDisplay) },
                ),
            )
            val gameTweakSource = remember { MutableInteractionSource() }
            Text(
                text = i18n("sidebar.module.game_tweak"),
                color = animateColorAsState(
                    when (destination == ModuleDestination.GameTweak || gameTweakSource.collectIsHoveredAsState().value) {
                        true -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                ).value,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier.clickable(
                    interactionSource = gameTweakSource,
                    indication = null,
                    onClick = { onDestinationChanged(ModuleDestination.GameTweak) },
                ),
            )
        }
    }
}
