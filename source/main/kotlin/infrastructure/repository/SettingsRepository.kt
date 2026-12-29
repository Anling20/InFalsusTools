package cn.anling.inftool.infrastructure.repository

import cn.anling.inftool.core.model.AddressContainer
import cn.anling.inftool.core.ranking.Ranking
import cn.anling.inftool.core.rating.InFalsusToolsPotentialAlgorithm
import cn.anling.inftool.core.song.ConstantTable
import cn.anling.inftool.infrastructure.remote.DataSource
import cn.anling.inftool.infrastructure.remote.VersionUpdateSource
import cn.anling.inftool.lib.core.*
import com.russhwolf.settings.Settings
import com.russhwolf.settings.int
import com.russhwolf.settings.string
import io.ktor.client.*
import kotlinx.serialization.json.Json

data class CatalogSnapshot(
    val constantTable: ConstantTable,
    val ranking: Ranking,
    val addressMap: Map<String, AddressContainer>,
    val defaultAddress: String,
)

sealed interface CatalogLoadState {
    value object Idle : CatalogLoadState
    value object Loading : CatalogLoadState
    value object Success : CatalogLoadState
    value class Failure(val error: ThrowableError) : CatalogLoadState
}

class SettingsRepository(
    settings: Settings,
    client: HttpClient,
    initialSaveFile: String,
) {
    var username by settings.string("Setting.username", "Player")
    var saveFilePath by settings.string("Setting.saveFile", initialSaveFile)
    var potentialAlgorithmKey by settings.string(
        key = "Setting.potentialAlgorithm",
        defaultValue = "builtin:${InFalsusToolsPotentialAlgorithm.id}",
    )

    var dataSourceKey by settings.string("Settings.dataSource", "builtin:github")
    var versionUpdateSourceKey by settings.string(
        key = "Setting.versionUpdateSource",
        defaultValue = "builtin:github",
    )

    var addressKey by settings.string("Setting.address", "init")
    var languageIndex by settings.int("Setting.language", 1)

    val dataSourceCandidates = listOf(
        DataSource.GitHub(client),
        DataSource.Gitee(client),
        DataSource.GitCode(client),
        DataSource.Cache,
    )

    fun dataSource(key: String): Result<DataSource, ThrowableError> = errorScope {
        val [type, content] = key.split(":", limit = 2)
        when (type) {
            "builtin" -> when (content) {
                "github" -> dataSourceCandidates.first { it is DataSource.GitHub }
                "gitcode" -> dataSourceCandidates.first { it is DataSource.GitCode }
                "gitee" -> dataSourceCandidates.first { it is DataSource.Gitee }
                "cache" -> dataSourceCandidates.first { it is DataSource.Cache }
                else -> raise(ThrowableError(Exception("Unknown builtin data source content: $content")))
            }

            else -> raise(ThrowableError(Exception("Unknown data source type: $type")))
        }
    }

    fun versionUpdateSource(key: String): Result<VersionUpdateSource, ThrowableError> = errorScope {
        val [type, content] = key.split(":", limit = 2)
        when (type) {
            "builtin" -> when (content) {
                "github" -> versionUpdateSourceCandidates.first { it is VersionUpdateSource.GitHub }
                "gitcode" -> versionUpdateSourceCandidates.first { it is VersionUpdateSource.GitCode }
                else -> raise(ThrowableError(Exception("Unknown builtin version update source content: $content")))
            }

            else -> raise(ThrowableError(Exception("Unknown version update source type: $type")))
        }
    }

    suspend fun fetchCatalog(dataSourceKey: String): Result<CatalogSnapshot, ThrowableError> = errorCatching {
        val source = dataSource(dataSourceKey).getOrThrow()

        val constantJson = source.open("constants.json").getOrThrow()
        val rankingJson = source.open("ranking.json").getOrThrow()
        val manifestJson = source.open("address/manifest.json").getOrThrow()

        val (default, files) = Json.decodeFromString<Manifest>(manifestJson)
        val addressJson = files.associateWith { file ->
            source.open("address/$file").getOrThrow()
        }
        val addressMap = addressJson.mapValues { [_, file] ->
            Json.decodeFromString<AddressContainer>(file)
        }

        if (source !is DataSource.Cache) {
            val cache = dataSourceCandidates.first { it is DataSource.Cache } as DataSource.Cache
            cache.save("constants.json", constantJson)
            cache.save("ranking.json", rankingJson)
            cache.save("address/manifest.json", manifestJson)
            addressJson.forEach { [file, json] ->
                cache.save("address/$file", json)
            }
        }

        CatalogSnapshot(
            constantTable = Json.decodeFromString(constantJson),
            ranking = Json.decodeFromString(rankingJson),
            addressMap = addressMap,
            defaultAddress = default,
        )
    }

    companion object {
        val versionUpdateSourceCandidates = listOf(
            VersionUpdateSource.GitHub,
            VersionUpdateSource.GitCode,
        )
    }
}
