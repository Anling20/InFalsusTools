package cn.anling.inftool.app

import cn.anling.inftool.infrastructure.updater.GitCodeProvider
import cn.anling.inftool.infrastructure.remote.VersionUpdateSource
import dev.nucleusframework.nativehttp.NativeHttpClient.withNativeSsl
import dev.nucleusframework.updater.NucleusUpdater
import dev.nucleusframework.updater.provider.GitHubProvider
import java.net.ProxySelector
import java.net.http.HttpClient

data class JvmAppGraph(
    val graph: AppGraph,
    val updater: NucleusUpdater,
)

fun createJvmAppGraph(): JvmAppGraph {
    val common = createAppGraph()
    val updater = NucleusUpdater {
        provider = when (common.settingsState.versionUpdateSource) {
            is VersionUpdateSource.GitHub -> GitHubProvider("Anling20", "InFalsusTools")
            is VersionUpdateSource.GitCode -> GitCodeProvider("Anling20", "InFalsusTools")
        }
        channel = "alpha"
        allowPrerelease = true
        httpClient = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NORMAL)
            .withNativeSsl()
            .proxy(ProxySelector.getDefault())
            .build()
    }
    return JvmAppGraph(common, updater)
}
