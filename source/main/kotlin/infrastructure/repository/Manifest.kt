package cn.anling.inftool.infrastructure.repository

import kotlinx.serialization.Serializable

@Serializable
data class Manifest(
    val default: String,
    val files: List<String>,
)
