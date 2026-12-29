package cn.anling.inftool.feature.potential_image

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.anling.inftool.core.model.ProcessedDiveRecord
import cn.anling.inftool.app.model.RenderRequest
import cn.anling.inftool.app.export.rememberImageExporter
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.core.parser.ImageGenerationType
import cn.anling.inftool.core.rating.PotentialAlgorithm
import cn.anling.inftool.core.song.ConstantTable
import cn.anling.inftool.ui.render.PotentialImageContent
import cn.anling.inftool.ui.util.unfocusOnPressEnter
import kotlinx.coroutines.channels.Channel

@Composable
context(_: LocalizationContext)
fun PotentialImageFeature(
    state: PotentialImageState,
    onOpenPreview: () -> Unit,
    onWaitingChanged: (Boolean) -> Unit,
    potentialAlgorithm: PotentialAlgorithm,
    historyRecords: List<ProcessedDiveRecord>,
    constantTable: ConstantTable,
    renderRequestChannel: Channel<RenderRequest>,
    snackbarHostState: SnackbarHostState,
    username: String,
    potential: Double,
) {
    val uiState by state.uiState.collectAsState()
    Content(
        uiState = uiState,
        onQualityChanged = state::onQualityChanged,
        onUseNeoCardChanged = state::onUseNeoCardChanged,
        onOpenPreview = onOpenPreview,
        onWaitingChanged = onWaitingChanged,
        potentialAlgorithm = potentialAlgorithm,
        historyRecords = historyRecords,
        constantTable = constantTable,
        renderRequestChannel = renderRequestChannel,
        snackbarHostState = snackbarHostState,
        username = username,
        potential = potential,
    )
}

@Composable
context(_: LocalizationContext)
private fun Content(
    uiState: PotentialImageUiState,
    onQualityChanged: (Int) -> Unit,
    onUseNeoCardChanged: (Boolean) -> Unit,
    onOpenPreview: () -> Unit,
    onWaitingChanged: (Boolean) -> Unit,
    potentialAlgorithm: PotentialAlgorithm,
    historyRecords: List<ProcessedDiveRecord>,
    constantTable: ConstantTable,
    renderRequestChannel: Channel<RenderRequest>,
    snackbarHostState: SnackbarHostState,
    username: String,
    potential: Double,
) {
    val exporter = rememberImageExporter(
        renderRequestChannel = renderRequestChannel,
        snackbarHostState = snackbarHostState,
        onWaitingChanged = onWaitingChanged,
    )
    ModulePotentialImageContent(
        uiState = uiState,
        onQualityChanged = onQualityChanged,
        onUseNeoCardChanged = onUseNeoCardChanged,
        onOpenPreview = onOpenPreview,
        onGenerate = { type ->
            exporter.export(
                type = type,
                suggestedName = "Potential",
                quality = uiState.quality,
                fileMessageKey = "module.potential_image.snackbar.generated_to_file",
                clipboardMessageKey = "module.potential_image.snackbar.generated_to_clipboard",
                prepare = { potentialAlgorithm.contents(historyRecords, constantTable) },
            ) { contents ->
                PotentialImageContent(
                    useNeoCard = uiState.useNeoCard,
                    username = username,
                    potential = potential,
                    algorithm = potentialAlgorithm,
                    contents = contents,
                )
            }
        },
    )
}

@Composable
context(_: LocalizationContext)
private fun ModulePotentialImageContent(
    uiState: PotentialImageUiState,
    onQualityChanged: (Int) -> Unit,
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
            val state = rememberTextFieldState(uiState.quality.toString())
            TextField(
                state = state,
                label = { Text(i18n("module.potential_image.quality")) },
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
                            val value = state.text.toString().toIntOrNull()?.let {
                                when (it !in 1..100) {
                                    true -> null
                                    else -> it
                                }
                            }
                            when (value) {
                                null -> state.edit { replace(0, length, uiState.quality.toString()) }
                                else -> onQualityChanged(value)
                            }
                        }
                    },
            )
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = i18n("module.potential_image.use_neo_card"),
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
                    text = i18n("module.potential_image.preview"),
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
                    text = i18n("module.potential_image.generate_to_file"),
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
                    text = i18n("module.potential_image.generate_to_clipboard"),
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 24.sp,
                    maxLines = 1,
                )
            }
        }
    }
}
