package cn.anling.inftool.app

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.anling.infalsustools.generated.resources.Res
import cn.anling.infalsustools.generated.resources.download
import cn.anling.infalsustools.generated.resources.home_background
import cn.anling.infalsustools.generated.resources.loading
import cn.anling.inftool.app.model.UpdateInfo
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.hazeBlur
import dev.chrisbanes.haze.blur.material3.Material3
import org.jetbrains.compose.resources.painterResource

@Composable
context(_: LocalizationContext)
fun AppOverlays(
    waiting: Boolean,
    updateInfo: UpdateInfo?,
    waitingHazeState: HazeState,
) {
    AnimatedVisibility(
        visible = waiting,
        enter = fadeIn() + slideInVertically { it },
        exit = fadeOut() + slideOutVertically { it },
    ) {
        WaitingOverlay(waitingHazeState)
    }

    AnimatedVisibility(
        visible = updateInfo != null,
        enter = fadeIn() + slideInVertically { it },
        exit = fadeOut() + slideOutVertically { it },
    ) {
        updateInfo?.let { UpdateOverlay(it, waitingHazeState) }
    }
}

@Composable
private fun WaitingOverlay(waitingHazeState: HazeState) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .hazeBlur(
                input = HazeInput.Sources(waitingHazeState),
                style = HazeBlurStyle.Material3 {
                    blurRadius(8.dp)
                }
            )
            .background(Color.Black.copy(alpha = 0.32F))
            .clickable(
                interactionSource = null,
                indication = null,
                onClick = {},
            ),
    ) {
        Icon(
            painter = painterResource(Res.drawable.loading),
            contentDescription = "Loading",
            tint = Color.White,
            modifier = Modifier
                .size(64.dp)
                .rotate(
                    degrees = rememberInfiniteTransition(label = "LoadingRotation")
                        .animateFloat(
                            initialValue = 0F,
                            targetValue = 360F,
                            animationSpec = infiniteRepeatable(
                                animation = tween(
                                    durationMillis = 1000,
                                    easing = LinearEasing,
                                ),
                            ),
                            label = "LoadingDegrees",
                        ).value,
                ),
        )
    }
}

@Composable
context(_: LocalizationContext)
private fun UpdateOverlay(
    updateInfo: UpdateInfo,
    waitingHazeState: HazeState,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .hazeBlur(
                input = HazeInput.Sources(waitingHazeState),
                style = HazeBlurStyle.Material3 {
                    blurRadius(8.dp)
                }
            )
            .background(Color.Black.copy(alpha = 0.32F))
            .clickable(
                interactionSource = null,
                indication = null,
            ) { updateInfo.onCancel() },
    ) {
        AnimatedContent(
            targetState = updateInfo,
            label = "UpdateOverlayContent",
        ) { currentInfo ->
            when (currentInfo) {
                is UpdateInfo.Update -> Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .width(600.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(null, null) {}
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(16.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(192.dp)
                            .clip(RoundedCornerShape(16.dp)),
                    ) {
                        Image(
                            painter = painterResource(Res.drawable.home_background),
                            contentDescription = null,
                            alignment = Alignment.BottomCenter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .size(384.dp, 192.dp),
                        )
                        Spacer(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .size(384.dp, 192.dp)
                                .background(
                                    brush = Brush.horizontalGradient(
                                        0.5F to MaterialTheme.colorScheme.primaryContainer,
                                        1.0F to MaterialTheme.colorScheme.primaryContainer.copy(
                                            alpha = 0.0F
                                        ),
                                    )
                                ),
                        )
                        Column(
                            verticalArrangement = Arrangement.spacedBy(
                                space = 12.dp,
                                alignment = Alignment.CenterVertically,
                            ),
                            modifier = Modifier
                                .fillMaxHeight()
                                .padding(start = 16.dp),
                        ) {
                            Text(
                                text = i18n("update.update_available"),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontSize = 24.sp,
                                lineHeight = 28.sp,
                                maxLines = 1,
                            )
                            Text(
                                text = currentInfo.version,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontSize = 24.sp,
                                lineHeight = 28.sp,
                                maxLines = 1,
                            )
                            Text(
                                text = currentInfo.time,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.5F),
                                fontSize = 18.sp,
                                lineHeight = 20.sp,
                                maxLines = 1,
                            )
                            Text(
                                text = currentInfo.size,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.5F),
                                fontSize = 18.sp,
                                lineHeight = 20.sp,
                                maxLines = 1,
                            )
                        }
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(
                            12.dp,
                            alignment = Alignment.End
                        ),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(100.dp, 40.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                                .clickable(onClick = currentInfo.onCancel),
                        ) {
                            Text(
                                text = i18n("update.later"),
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75F),
                                fontSize = 16.sp,
                                lineHeight = 20.sp,
                                maxLines = 1,
                            )
                        }
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(100.dp, 40.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .clickable(onClick = currentInfo.onUpdate),
                        ) {
                            Text(
                                text = i18n("update.update"),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontSize = 16.sp,
                                lineHeight = 20.sp,
                                maxLines = 1,
                            )
                        }
                    }
                }

                is UpdateInfo.Downloading -> Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .width(600.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(null, null) {}
                        .background(MaterialTheme.colorScheme.surface)
                        .padding(16.dp),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.download),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(48.dp),
                        )
                        Text(
                            text = i18n("update.downloading"),
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = 24.sp,
                            lineHeight = 28.sp,
                            maxLines = 1,
                        )
                    }
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        LinearProgressIndicator(
                            progress = { currentInfo.percent / 100 },
                            modifier = Modifier.fillMaxWidth(),
                        )
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = currentInfo.downloaded + " / " + currentInfo.total,
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5F),
                                fontSize = 16.sp,
                                lineHeight = 20.sp,
                                maxLines = 1,
                            )
                            Text(
                                text = "${currentInfo.percent.toInt()}%",
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5F),
                                fontSize = 16.sp,
                                lineHeight = 20.sp,
                                maxLines = 1,
                            )
                        }
                    }
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(
                            12.dp,
                            alignment = Alignment.End
                        ),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(100.dp, 40.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainer)
                                .clickable(onClick = currentInfo.onCancel),
                        ) {
                            Text(
                                text = i18n("update.cancel"),
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75F),
                                fontSize = 16.sp,
                                lineHeight = 20.sp,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
    }
}
