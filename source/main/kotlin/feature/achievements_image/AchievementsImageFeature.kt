package cn.anling.inftool.feature.achievements_image

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.anling.inftool.core.model.Difficult
import cn.anling.inftool.core.model.ProcessedDiveRecord
import cn.anling.inftool.app.model.RenderRequest
import cn.anling.inftool.app.export.rememberImageExporter
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.core.parser.ImageGenerationType
import cn.anling.inftool.core.rating.PotentialAlgorithm
import cn.anling.inftool.core.song.ConstantTable
import cn.anling.inftool.ui.render.AchievementsImageContent
import cn.anling.inftool.ui.util.unfocusOnPressEnter
import kotlinx.coroutines.channels.Channel

@Composable
context(_: LocalizationContext)
fun AchievementsImageFeature(
    state: AchievementsImageState,
    onOpenPreview: () -> Unit,
    onWaitingChanged: (Boolean) -> Unit,
    renderRequestChannel: Channel<RenderRequest>,
    snackbarHostState: SnackbarHostState,
    username: String,
    potential: Double,
    potentialAlgorithm: PotentialAlgorithm,
    highScores: List<ProcessedDiveRecord>,
    constantTable: ConstantTable,
) {
    val uiState by state.uiState.collectAsState()
    Content(
        uiState = uiState,
        onQualityChanged = state::onQualityChanged,
        onMinLevelLimitChanged = state::onMinLevelLimitChanged,
        onMaxLevelLimitChanged = state::onMaxLevelLimitChanged,
        onMinDifficultSelectChanged = state::onMinDifficultSelectChanged,
        onEvoDifficultSelectChanged = state::onEvoDifficultSelectChanged,
        onUltDifficultSelectChanged = state::onUltDifficultSelectChanged,
        onFbdDifficultSelectChanged = state::onFbdDifficultSelectChanged,
        onUseNeoCardChanged = state::onUseNeoCardChanged,
        onOpenPreview = onOpenPreview,
        onWaitingChanged = onWaitingChanged,
        renderRequestChannel = renderRequestChannel,
        snackbarHostState = snackbarHostState,
        username = username,
        potential = potential,
        potentialAlgorithm = potentialAlgorithm,
        highScores = highScores,
        constantTable = constantTable,
    )
}

@Composable
context(_: LocalizationContext)
private fun Content(
    uiState: AchievementsImageUiState,
    onQualityChanged: (Int) -> Unit,
    onMinLevelLimitChanged: (Double) -> Unit,
    onMaxLevelLimitChanged: (Double) -> Unit,
    onMinDifficultSelectChanged: (Boolean) -> Unit,
    onEvoDifficultSelectChanged: (Boolean) -> Unit,
    onUltDifficultSelectChanged: (Boolean) -> Unit,
    onFbdDifficultSelectChanged: (Boolean) -> Unit,
    onUseNeoCardChanged: (Boolean) -> Unit,
    onOpenPreview: () -> Unit,
    onWaitingChanged: (Boolean) -> Unit,
    renderRequestChannel: Channel<RenderRequest>,
    snackbarHostState: SnackbarHostState,
    username: String,
    potential: Double,
    potentialAlgorithm: PotentialAlgorithm,
    highScores: List<ProcessedDiveRecord>,
    constantTable: ConstantTable,
) {
    val exporter = rememberImageExporter(
        renderRequestChannel = renderRequestChannel,
        snackbarHostState = snackbarHostState,
        onWaitingChanged = onWaitingChanged,
    )
    ModuleAchievementsImageContent(
        uiState = uiState,
        onQualityChanged = onQualityChanged,
        onMinLevelLimitChanged = onMinLevelLimitChanged,
        onMaxLevelLimitChanged = onMaxLevelLimitChanged,
        onMinDifficultSelectChanged = onMinDifficultSelectChanged,
        onEvoDifficultSelectChanged = onEvoDifficultSelectChanged,
        onUltDifficultSelectChanged = onUltDifficultSelectChanged,
        onFbdDifficultSelectChanged = onFbdDifficultSelectChanged,
        onUseNeoCardChanged = onUseNeoCardChanged,
        onOpenPreview = onOpenPreview,
        onGenerate = { type ->
            exporter.export(
                type = type,
                suggestedName = "Achievements",
                quality = uiState.quality,
                fileMessageKey = "module.achievements_image.snackbar.generated_to_file",
                clipboardMessageKey = "module.achievements_image.snackbar.generated_to_clipboard",
                prepare = {
                    buildList {
                        if (uiState.minDifficultSelect) {
                            add(Difficult.MIN)
                        }
                        if (uiState.evoDifficultSelect) {
                            add(Difficult.EVO)
                        }
                        if (uiState.ultDifficultSelect) {
                            add(Difficult.ULT)
                        }
                        if (uiState.fbdDifficultSelect) {
                            add(Difficult.FBD)
                        }
                    }
                },
            ) { difficulties ->
                AchievementsImageContent(
                    useNeoCard = uiState.useNeoCard,
                    username = username,
                    potential = potential,
                    algorithm = potentialAlgorithm,
                    highScores = highScores,
                    constantTable = constantTable,
                    min = uiState.minLevelLimit,
                    max = uiState.maxLevelLimit,
                    difficulties = difficulties,
                )
            }
        },
    )
}

@Composable
context(_: LocalizationContext)
fun ModuleAchievementsImageContent(
    uiState: AchievementsImageUiState,
    onQualityChanged: (Int) -> Unit,
    onMinLevelLimitChanged: (Double) -> Unit,
    onMaxLevelLimitChanged: (Double) -> Unit,
    onMinDifficultSelectChanged: (Boolean) -> Unit,
    onEvoDifficultSelectChanged: (Boolean) -> Unit,
    onUltDifficultSelectChanged: (Boolean) -> Unit,
    onFbdDifficultSelectChanged: (Boolean) -> Unit,
    onUseNeoCardChanged: (Boolean) -> Unit,
    onOpenPreview: () -> Unit,
    onGenerate: (ImageGenerationType) -> Unit,
) {
    val focusManager = LocalFocusManager.current
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier
                .weight(1.0F)
                .fillMaxWidth(),
        ) {
            val qualityState = rememberTextFieldState(uiState.quality.toString())
            val minState = rememberTextFieldState(uiState.minLevelLimit.toString())
            val maxState = rememberTextFieldState(uiState.maxLevelLimit.toString())
            TextField(
                state = qualityState,
                label = { Text(i18n("module.achievements_image.quality")) },
                lineLimits = TextFieldLineLimits.SingleLine,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = TextFieldDefaults.colors().focusedContainerColor.copy(alpha = 0.6F),
                    unfocusedContainerColor = TextFieldDefaults.colors().unfocusedContainerColor.copy(alpha = 0.6F),
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .unfocusOnPressEnter(focusManager)
                    .onFocusChanged { focusState ->
                        if (!focusState.isFocused) {
                            val value = qualityState.text.toString().toIntOrNull()?.let {
                                when (it !in 1..100) {
                                    true -> null
                                    else -> it
                                }
                            }
                            when (value) {
                                null -> qualityState.edit { replace(0, length, uiState.quality.toString()) }
                                else -> onQualityChanged(value)
                            }
                        }
                    },
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                TextField(
                    state = minState,
                    label = { Text(i18n("module.achievements_image.minimal_level_limit")) },
                    lineLimits = TextFieldLineLimits.SingleLine,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = TextFieldDefaults.colors().focusedContainerColor.copy(alpha = 0.6F),
                        unfocusedContainerColor = TextFieldDefaults.colors().unfocusedContainerColor.copy(alpha = 0.6F),
                    ),
                    modifier = Modifier
                        .weight(1.0F)
                        .unfocusOnPressEnter(focusManager)
                        .onFocusChanged { focusState ->
                            if (!focusState.isFocused) {
                                val value = minState.text.toString().toDoubleOrNull()?.let {
                                    when (it !in 0.0..uiState.maxLevelLimit) {
                                        true -> null
                                        else -> it
                                    }
                                }
                                when (value) {
                                    null -> minState.edit { replace(0, length, uiState.minLevelLimit.toString()) }
                                    else -> onMinLevelLimitChanged(value)
                                }
                            }
                        },
                )
                TextField(
                    state = maxState,
                    label = { Text(i18n("module.achievements_image.maximum_level_limit")) },
                    lineLimits = TextFieldLineLimits.SingleLine,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = TextFieldDefaults.colors().focusedContainerColor.copy(alpha = 0.6F),
                        unfocusedContainerColor = TextFieldDefaults.colors().unfocusedContainerColor.copy(alpha = 0.6F),
                    ),
                    modifier = Modifier
                        .weight(1.0F)
                        .unfocusOnPressEnter(focusManager)
                        .onFocusChanged { focusState ->
                            if (!focusState.isFocused) {
                                val value = maxState.text.toString().toDoubleOrNull()?.let {
                                    when (it < uiState.minLevelLimit) {
                                        true -> null
                                        else -> it
                                    }
                                }
                                when (value) {
                                    null -> maxState.edit { replace(0, length, uiState.maxLevelLimit.toString()) }
                                    else -> onMaxLevelLimitChanged(value)
                                }
                            }
                        },
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = i18n("module.achievements_image.difficulties_limit"),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "MIN",
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Checkbox(
                            checked = uiState.minDifficultSelect,
                            onCheckedChange = onMinDifficultSelectChanged,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "EVO",
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Checkbox(
                            checked = uiState.evoDifficultSelect,
                            onCheckedChange = onEvoDifficultSelectChanged,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "ULT",
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Checkbox(
                            checked = uiState.ultDifficultSelect,
                            onCheckedChange = onUltDifficultSelectChanged,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "FBD",
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Checkbox(
                            checked = uiState.fbdDifficultSelect,
                            onCheckedChange = onFbdDifficultSelectChanged,
                        )
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = i18n("module.achievements_image.use_neo_card"),
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Checkbox(
                    checked = uiState.useNeoCard,
                    onCheckedChange = onUseNeoCardChanged,
                )
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.End,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(340.dp, 64.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6F))
                    .clickable(onClick = onOpenPreview),
            ) {
                Text(
                    text = i18n("module.achievements_image.preview"),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 24.sp,
                    maxLines = 1,
                )
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(340.dp, 64.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6F))
                    .clickable { onGenerate(ImageGenerationType.File) },
            ) {
                Text(
                    text = i18n("module.achievements_image.generate_to_file"),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 24.sp,
                    maxLines = 1,
                )
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(340.dp, 64.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.6F))
                    .clickable { onGenerate(ImageGenerationType.Clipboard) },
            ) {
                Text(
                    text = i18n("module.achievements_image.generate_to_clipboard"),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 24.sp,
                    maxLines = 1,
                )
            }
        }
    }
}
