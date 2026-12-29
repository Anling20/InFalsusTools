package cn.anling.inftool.feature.play_histories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cn.anling.inftool.core.model.ProcessedDiveRecord
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.core.util.or
import cn.anling.inftool.ui.components.DiveCardFlat

@Composable
context(_: LocalizationContext)
fun PlayHistoriesFeature(
    state: PlayHistoriesState,
    fullRecords: List<ProcessedDiveRecord>,
) {
    val uiState by state.uiState.collectAsState()
    val filteredRecords = remember(uiState.query, fullRecords) {
        fullRecords.filter { (song) ->
            val search = uiState.query.lowercase()
            or(
                search in song.id.toString(),
                search in song.name,
                search in i18n("song_title.${song.name}").lowercase(),
            )
        }.reversed()
    }
    Content(
        uiState = uiState,
        onQueryChanged = { state.onQueryChanged(it) },
        records = filteredRecords,
    )
}

@Composable
context(_: LocalizationContext)
private fun Content(
    uiState: PlayHistoriesUiState,
    onQueryChanged: (String) -> Unit,
    records: List<ProcessedDiveRecord>,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        TextField(
            value = uiState.query,
            onValueChange = onQueryChanged,
            label = { Text(i18n("module.play_histories.search")) },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = TextFieldDefaults.colors().focusedContainerColor.copy(alpha = 0.6F),
                unfocusedContainerColor = TextFieldDefaults.colors().unfocusedContainerColor.copy(alpha = 0.6F),
            ),
        )
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            items(records) { (song, difficult, score, clearType, judgement, potential, grading, level) ->
                DiveCardFlat(
                    clearType = clearType,
                    image = song.name,
                    difficult = difficult,
                    level = level,
                    titleKey = "song_title.${song.name}",
                    score = score,
                    potential = potential,
                    grading = grading,
                    judgement = judgement,
                )
            }
        }
    }
}
