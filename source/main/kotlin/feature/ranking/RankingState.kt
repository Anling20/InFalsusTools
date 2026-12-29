package cn.anling.inftool.feature.ranking

import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.core.util.or
import cn.anling.inftool.core.ranking.Difficult
import cn.anling.inftool.core.ranking.Difficult.*
import cn.anling.inftool.core.song.Song
import cn.anling.inftool.core.song.Songs
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class RankingUiState(
    val query: String = "",
    val songs: List<Pair<Song, Difficult>> = emptyList(),
    val selection: Pair<Song, Difficult>? = null,
)

class RankingState {
    val uiState: StateFlow<RankingUiState>
        field = MutableStateFlow(RankingUiState(songs = songs))

    context(_: LocalizationContext)
    fun onQueryChanged(query: String) = uiState.update { state ->
        val filteredSongs = songs.filter { [song] ->
            val search = query.lowercase()
            or(
                search in song.id.toString(),
                search in song.name,
                search in i18n("song_title.${song.name}").lowercase(),
            )
        }
        state.copy(
            query = query,
            songs = filteredSongs,
        )
    }

    fun onSelected(song: Song, difficult: Difficult) = uiState.update { state ->
        state.copy(selection = song to difficult)
    }

    fun onBack() = uiState.update { state ->
        state.copy(selection = null)
    }

    companion object {
        private val songs = Songs.entries
            .flatMap {
                listOf(
                    it to Minimal,
                    it to Evolved,
                    it to Ultimate,
                    it to Forbidden,
                )
            }
            .sortedWith(compareBy<Pair<Song, Difficult>> { it.first.id }.thenBy { it.second.ordinal })
    }
}
