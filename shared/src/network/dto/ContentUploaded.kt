package com.zhchmmx.welearn.network.dto

import kotlinx.serialization.Serializable

/** PUT /v1/documents/{id}/content 的响应 */
@Serializable
data class ContentUploaded(
    val id: String,
    val upload_status: String,
    val modified_at: String,
)
