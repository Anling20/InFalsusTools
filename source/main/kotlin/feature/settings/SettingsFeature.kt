package cn.anling.inftool.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import cn.anling.infalsustools.generated.resources.Res
import cn.anling.infalsustools.generated.resources.folder_open
import cn.anling.inftool.ui.components.ClickableTextField
import cn.anling.inftool.ui.components.DropdownMenu
import cn.anling.inftool.infrastructure.repository.CatalogLoadState
import cn.anling.inftool.core.i18n.Language
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.currentLanguage
import cn.anling.inftool.core.i18n.i18n
import cn.anling.inftool.core.rating.PotentialAlgorithm
import cn.anling.inftool.state.SettingsState
import cn.anling.inftool.ui.util.unfocusOnPressEnter
import io.github.vinceglb.filekit.FileKit
import io.github.vinceglb.filekit.absolutePath
import io.github.vinceglb.filekit.dialogs.FileKitMode
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.openFilePicker
import io.github.vinceglb.filekit.exists
import io.github.vinceglb.filekit.isDirectory
import io.github.vinceglb.filekit.parent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource

@Composable
context(_: LocalizationContext)
fun SettingsFeature(
    state: SettingsState,
    onUpdateGameRecords: suspend () -> Unit,
    snackbarHostState: SnackbarHostState,
    onWaitingChanged: (Boolean) -> Unit,
) {
    Content(
        state = state,
        onUpdateGameRecords = onUpdateGameRecords,
        snackbarHostState = snackbarHostState,
        onWaitingChanged = onWaitingChanged,
    )
}

@Composable
context(_: LocalizationContext)
private fun Content(
    scope: CoroutineScope = rememberCoroutineScope(),
    focusManager: FocusManager = LocalFocusManager.current,
    state: SettingsState,
    onUpdateGameRecords: suspend () -> Unit,
    snackbarHostState: SnackbarHostState,
    onWaitingChanged: (Boolean) -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        val usernameState = rememberTextFieldState(state.username)
        TextField(
            state = usernameState,
            label = { Text(i18n("setting.username")) },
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
                        state.onUsernameChanged(usernameState.text.toString())
                    }
                },
        )
        ClickableTextField(
            value = state.saveFile.absolutePath(),
            label = { Text(i18n("setting.save_file")) },
            trailingIcon = {
                Icon(
                    painter = painterResource(Res.drawable.folder_open),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = TextFieldDefaults.colors().focusedContainerColor.copy(alpha = 0.6F),
                unfocusedContainerColor = TextFieldDefaults.colors().unfocusedContainerColor.copy(alpha = 0.6F),
            ),
            onClick = {
                val file = FileKit.openFilePicker(
                    type = FileKitType.File("sav"),
                    mode = FileKitMode.Single,
                    directory = state.saveFile.parent()?.let {
                        when (it.exists() && it.isDirectory()) {
                            true -> it
                            else -> null
                        }
                    },
                )
                if (file != null) {
                    state.onSaveFileChanged(file)
                    scope.launch(Dispatchers.IO) {
                        onUpdateGameRecords()
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
        )

        DropdownMenu(
            text = state.potentialAlgorithm.name,
            label = i18n("setting.potential_algorithm"),
        ) { onExpandedChange ->
            PotentialAlgorithm.builtin.forEach { algorithm ->
                DropdownMenuItem(
                    text = { Text(algorithm.name) },
                    onClick = {
                        onExpandedChange(false)
                        state.onPotentialAlgorithmChanged(algorithm)
                        scope.launch(Dispatchers.IO) {
                            onUpdateGameRecords()
                        }
                    },
                )
            }
        }
        DropdownMenu(
            text = state.addressKey.dropLast(".json".length),
            label = i18n("setting.memory_address_version"),
        ) { onExpandedChange ->
            state.addressMap.forEach { [file] ->
                DropdownMenuItem(
                    text = { Text(file.dropLast(".json".length)) },
                    onClick = {
                        onExpandedChange(false)
                        state.onAddressKeyChanged(file)
                    },
                )
            }
        }
        DropdownMenu(
            text = i18n(state.dataSource.i18nKey),
            label = i18n("setting.data_source"),
        ) { onExpandedChange ->
            state.dataSourceCandidates.forEach { item ->
                DropdownMenuItem(
                    text = { Text(i18n(item.i18nKey)) },
                    onClick = {
                        onExpandedChange(false)
                        state.onDataSourceChanged(item)
                        scope.launch {
                            onWaitingChanged(true)
                            launch {
                                snackbarHostState.showSnackbar(i18n("setting.snackbar.data_updating"))
                            }
                            state.refreshCatalog()
                            when (val catalogLoadState = state.catalogLoadState.value) {
                                CatalogLoadState.Success -> {
                                    onUpdateGameRecords()
                                    launch {
                                        snackbarHostState.showSnackbar(i18n("setting.snackbar.data_update_finished"))
                                    }
                                }

                                is CatalogLoadState.Failure -> {
                                    val throwable = catalogLoadState.error.throwable
                                    throwable.printStackTrace()
                                    launch {
                                        snackbarHostState.showSnackbar("${i18n("setting.snackbar.data_update_failed")}: ${throwable.message}")
                                    }
                                }

                                CatalogLoadState.Idle, CatalogLoadState.Loading -> Unit
                            }
                            onWaitingChanged(false)
                        }
                    },
                )
            }
        }
        DropdownMenu(
            text = i18n(state.versionUpdateSource.i18nKey),
            label = i18n("setting.version_update_source"),
        ) { onExpandedChange ->
            state.versionUpdateSourceCandidates.forEach { item ->
                DropdownMenuItem(
                    text = { Text(i18n(item.i18nKey)) },
                    onClick = {
                        onExpandedChange(false)
                        state.onVersionUpdateSourceChanged(item)
                    },
                )
            }
        }
        DropdownMenu(
            text = state.language.displayText,
            label = i18n("setting.language"),
        ) { onExpandedChange ->
            Language.entries.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item.displayText) },
                    onClick = {
                        onExpandedChange(false)
                        state.onLanguageChanged(item)
                        currentLanguage = item
                    },
                )
            }
        }
    }
}
