package com.zhchmmx.welearn.network.dto

import kotlinx.serialization.Serializable

/** POST /v1/documents 的请求体 */
@Serializable
data class CreateDocument(
    val title: String,
    val type: String,
)
