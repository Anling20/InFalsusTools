package cn.anling.inftool.page.module

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cn.anling.inftool.DiveCardFlat
import cn.anling.inftool.ProcessedDiveRecord
import cn.anling.inftool.localization.LocalizationContext
import cn.anling.inftool.localization.i18n
import cn.anling.inftool.or
import java.util.Locale.getDefault

object PlayHistories {
    class ViewModel(
        val records: List<ProcessedDiveRecord>
    ) {
        val searchBarState = TextFieldState("")
    }

    @Composable
    context(_: LocalizationContext)
    fun Page(vm: ViewModel) {
        Content(vm)
    }

    @Composable
    context(_: LocalizationContext)
    private fun Content(vm: ViewModel) {
        Column(
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            TextField(
                state = vm.searchBarState,
                label = { Text(i18n("module.play_histories.search")) },
                lineLimits = TextFieldLineLimits.SingleLine,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = TextFieldDefaults.colors().focusedContainerColor.copy(alpha = 0.6F),
                    unfocusedContainerColor = TextFieldDefaults.colors().unfocusedContainerColor.copy(alpha = 0.6F),
                ),
            )
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                items(
                    vm.records
                        .filter { (song, _) ->
                            val search = vm.searchBarState.text.toString().lowercase(getDefault())
                            or(
                                search in song.id.toString(),
                                search in song.name,
                                search in i18n("song_title.${song.name}").lowercase(getDefault()),
                            )
                        }
                        .reversed()
                ) { record ->
                    DiveCardFlat(
                        clearType = record.clearType,
                        image = record.song.name,
                        difficult = record.difficult,
                        level = record.level,
                        titleKey = "song_title.${record.song.name}",
                        score = record.score,
                        potential = record.potential,
                        grading = record.grading,
                        judgement = record.judgement,
                    )
                }
            }
        }
    }
}