package cn.anling.inftool.feature.more

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.anling.infalsustools.generated.resources.Res
import cn.anling.infalsustools.generated.resources.folder_open
import cn.anling.infalsustools.generated.resources.github
import cn.anling.inftool.core.i18n.LocalizationContext
import cn.anling.inftool.core.i18n.i18n
import org.jetbrains.compose.resources.painterResource

@Composable
context(_: LocalizationContext)
fun MoreFeature(
    state: MoreState,
    onCheckUpdate: () -> Unit,
    onHistoryVersions: () -> Unit,
    onOpenDataFolder: () -> Unit,
    onOpenGitHub: () -> Unit,
) {
    val uiState by state.uiState.collectAsState()
    Content(
        uiState = uiState,
        onCheckUpdate = onCheckUpdate,
        onHistoryVersions = onHistoryVersions,
        onOpenDataFolder = onOpenDataFolder,
        onOpenGitHub = onOpenGitHub,
    )
}

@Composable
context(_: LocalizationContext)
private fun Content(
    uiState: MoreUiState,
    onCheckUpdate: () -> Unit,
    onHistoryVersions: () -> Unit,
    onOpenDataFolder: () -> Unit,
    onOpenGitHub: () -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(64.dp),
        modifier = Modifier.fillMaxSize(),
    ) {
        InFalsusTools(
            onCheckUpdate = onCheckUpdate,
            onHistoryVersions = onHistoryVersions,
            onOpenDataFolder = onOpenDataFolder,
            onOpenGitHub = onOpenGitHub,
        )
        About(
            uiState = uiState,
        )
    }
}

@Composable
context(_: LocalizationContext)
private fun InFalsusTools(
    onCheckUpdate: () -> Unit,
    onHistoryVersions: () -> Unit,
    onOpenDataFolder: () -> Unit,
    onOpenGitHub: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = i18n("title"),
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 24.sp,
            lineHeight = 28.sp,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(250.dp, 60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.5F))
                    .clickable(onClick = onCheckUpdate),
            ) {
                Text(
                    text = i18n("more.check_update"),
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 20.sp,
                    lineHeight = 24.sp,
                )
            }
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(250.dp, 60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.5F))
                    .clickable(onClick = onHistoryVersions),
            ) {
                Text(
                    text = i18n("more.history_versions"),
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 20.sp,
                    lineHeight = 24.sp,
                )
            }
        }
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.5F))
                .clickable(onClick = onOpenDataFolder),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 16.dp),
            ) {
                Icon(
                    painter = painterResource(Res.drawable.folder_open),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.size(36.dp),
                )
                Text(
                    text = i18n("more.open_data_folder"),
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 20.sp,
                    lineHeight = 24.sp,
                )
            }
        }
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.5F))
                .clickable(onClick = onOpenGitHub),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 16.dp),
            ) {
                Icon(
                    painter = painterResource(Res.drawable.github),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.size(36.dp),
                )
                Text(
                    text = i18n("more.open_github"),
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 20.sp,
                    lineHeight = 24.sp,
                )
            }
        }
    }
}

@Composable
context(_: LocalizationContext)
private fun About(uiState: MoreUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = i18n("more.about"),
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 24.sp,
            lineHeight = 28.sp,
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = i18n("more.version"),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 20.sp,
                lineHeight = 24.sp,
            )
            Text(
                text = uiState.version,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 20.sp,
                lineHeight = 24.sp,
            )
        }
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = i18n("more.update_channel"),
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 20.sp,
                lineHeight = 24.sp,
            )
            Text(
                text = uiState.channel,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 20.sp,
                lineHeight = 24.sp,
            )
        }
    }
}
