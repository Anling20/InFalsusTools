package cn.anling.inftool.state

import cn.anling.inftool.core.model.AddressContainer
import cn.anling.inftool.infrastructure.repository.CatalogLoadState
import cn.anling.inftool.infrastructure.repository.CatalogSnapshot
import cn.anling.inftool.infrastructure.repository.SettingsRepository
import cn.anling.inftool.lib.core.*
import cn.anling.inftool.core.i18n.Language
import cn.anling.inftool.core.rating.InFalsusToolsPotentialAlgorithm
import cn.anling.inftool.core.rating.PotentialAlgorithm
import cn.anling.inftool.core.ranking.Ranking
import cn.anling.inftool.infrastructure.remote.DataSource
import cn.anling.inftool.infrastructure.remote.VersionUpdateSource
import cn.anling.inftool.core.song.ConstantTable
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.absolutePath
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class SettingsUiState(
    val username: String,
    val saveFile: PlatformFile,
    val potentialAlgorithm: PotentialAlgorithm,
    val dataSource: DataSource,
    val versionUpdateSource: VersionUpdateSource,
    val language: Language,
    val addressKey: String,
)

class SettingsState(private val repository: SettingsRepository) {
    val uiState: StateFlow<SettingsUiState>
        field = MutableStateFlow(
            SettingsUiState(
                username = repository.username,
                saveFile = PlatformFile(repository.saveFilePath),
                potentialAlgorithm = resolvePotentialAlgorithm(),
                dataSource = resolveDataSource(),
                versionUpdateSource = resolveVersionUpdateSource(),
                language = resolveLanguage(),
                addressKey = repository.addressKey,
            )
        )

    val catalogLoadState: StateFlow<CatalogLoadState>
        field = MutableStateFlow<CatalogLoadState>(CatalogLoadState.Idle)

    val catalog: StateFlow<CatalogSnapshot?>
        field = MutableStateFlow<CatalogSnapshot?>(null)

    val username: String
        get() = uiState.value.username

    val saveFile: PlatformFile
        get() = uiState.value.saveFile

    val potentialAlgorithm: PotentialAlgorithm
        get() = uiState.value.potentialAlgorithm

    val dataSource: DataSource
        get() = uiState.value.dataSource

    val versionUpdateSource: VersionUpdateSource
        get() = uiState.value.versionUpdateSource

    val language: Language
        get() = uiState.value.language

    val addressKey: String
        get() = uiState.value.addressKey

    val constantTable: ConstantTable
        get() = catalog.value?.constantTable ?: emptyMap()

    val ranking: Ranking
        get() = catalog.value?.ranking ?: emptyMap()

    val addressMap: Map<String, AddressContainer>
        get() = catalog.value?.addressMap ?: emptyMap()

    val addressContainer: AddressContainer
        get() = addressMap[addressKey] ?: AddressContainer.empty

    val dataSourceCandidates
        get() = repository.dataSourceCandidates

    val versionUpdateSourceCandidates
        get() = SettingsRepository.versionUpdateSourceCandidates

    fun onUsernameChanged(username: String) = uiState.update {
        repository.username = username
        it.copy(username = username)
    }

    fun onSaveFileChanged(saveFile: PlatformFile) = uiState.update {
        repository.saveFilePath = saveFile.absolutePath()
        it.copy(saveFile = saveFile)
    }

    fun onPotentialAlgorithmChanged(potentialAlgorithm: PotentialAlgorithm) = uiState.update {
        repository.potentialAlgorithmKey = "builtin:${potentialAlgorithm.id}"
        it.copy(potentialAlgorithm = potentialAlgorithm)
    }

    fun onDataSourceChanged(dataSource: DataSource) = uiState.update {
        repository.dataSourceKey = dataSource.toSettingKey()
        it.copy(dataSource = dataSource)
    }

    fun onVersionUpdateSourceChanged(versionUpdateSource: VersionUpdateSource) = uiState.update {
        repository.versionUpdateSourceKey = versionUpdateSource.toSettingKey()
        it.copy(versionUpdateSource = versionUpdateSource)
    }

    fun onLanguageChanged(language: Language) = uiState.update {
        repository.languageIndex = language.ordinal
        it.copy(language = language)
    }

    fun onAddressKeyChanged(addressKey: String) {
        if (addressKey !in addressMap) {
            return
        }
        uiState.update {
            repository.addressKey = addressKey
            it.copy(addressKey = addressKey)
        }
    }

    suspend fun refreshCatalog() {
        catalogLoadState.update { CatalogLoadState.Loading }
        when (val result = repository.fetchCatalog(repository.dataSourceKey)) {
            is Result.Success -> {
                val snapshot = result.value
                catalogLoadState.update { CatalogLoadState.Success }
                catalog.update { snapshot }
                if (addressKey == "init" || addressKey !in snapshot.addressMap) {
                    uiState.update {
                        repository.addressKey = snapshot.defaultAddress
                        it.copy(addressKey = snapshot.defaultAddress)
                    }
                }
            }

            is Result.Failure -> catalogLoadState.update { CatalogLoadState.Failure(result.error) }
        }
    }

    private fun resolvePotentialAlgorithm(): PotentialAlgorithm = errorScope {
        val [type, content] = repository.potentialAlgorithmKey.split(":", limit = 2)
        when (type) {
            "builtin" -> PotentialAlgorithm.builtin.find { it.id == content }
                ?: raise(ThrowableError(Exception("Unknown builtin potential algorithm: $content")))

            else -> raise(ThrowableError(Exception("Unknown potential algorithm type: ${repository.potentialAlgorithmKey}")))
        }
    }.getOrElse { error ->
        error.throwable.printStackTrace()
        repository.potentialAlgorithmKey = "builtin:${InFalsusToolsPotentialAlgorithm.id}"
        InFalsusToolsPotentialAlgorithm
    }

    private fun resolveDataSource(): DataSource =
        repository.dataSource(repository.dataSourceKey).getOrElse { (throwable) ->
            throwable.printStackTrace()
            repository.dataSourceKey = "builtin:github"
            repository.dataSourceCandidates.first { it is DataSource.GitHub }
        }

    private fun resolveVersionUpdateSource(): VersionUpdateSource =
        repository.versionUpdateSource(repository.versionUpdateSourceKey).getOrElse { (throwable) ->
            throwable.printStackTrace()
            repository.versionUpdateSourceKey = "builtin:github"
            VersionUpdateSource.GitHub
        }

    private fun resolveLanguage(): Language = Language.entries.getOrNull(repository.languageIndex)
        ?: run {
            repository.languageIndex = Language.SimplifiedChinese.ordinal
            Language.SimplifiedChinese
        }

    private fun DataSource.toSettingKey(): String = when (this) {
        is DataSource.GitHub -> "builtin:github"
        is DataSource.GitCode -> "builtin:gitcode"
        is DataSource.Gitee -> "builtin:gitee"
        DataSource.Cache -> "builtin:cache"
    }

    private fun VersionUpdateSource.toSettingKey(): String = when (this) {
        VersionUpdateSource.GitHub -> "builtin:github"
        VersionUpdateSource.GitCode -> "builtin:gitcode"
    }
}
