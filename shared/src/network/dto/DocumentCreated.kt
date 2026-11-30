package com.zhchmmx.welearn.network.dto

import kotlinx.serialization.Serializable

/** POST /v1/documents 的响应：刚建好的空记录，内容还没传 */
@Serializable
data class DocumentCreated(
    val id: String,
    val title: String,
    val upload_status: String,
)
