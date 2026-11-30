package com.zhchmmx.welearn.network.dto

import kotlinx.serialization.Serializable

/** GET /v1/documents 列表里的一项 */
@Serializable
data class Document(
    val id: String,
    val type: String,
    val title: String,
    val upload_status: String,
    val last_opened_at: String,
)
