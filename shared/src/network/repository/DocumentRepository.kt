package com.zhchmmx.welearn.network.repository

import com.zhchmmx.welearn.network.client.apiHttpClient
import com.zhchmmx.welearn.network.dto.ContentUploaded
import com.zhchmmx.welearn.network.dto.CreateDocument
import com.zhchmmx.welearn.network.dto.Document
import com.zhchmmx.welearn.network.dto.DocumentCreated
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class DocumentRepository {
    suspend fun list(): List<Document> {
        return apiHttpClient.get("v1/documents")
            .body<List<Document>>()
    }

    suspend fun create(title: String, type: String): DocumentCreated {
        return apiHttpClient.post("v1/documents") {
            setBody(CreateDocument(title = title, type = type))
        }.body<DocumentCreated>()
    }

    suspend fun uploadContent(id: String, bytes: ByteArray): ContentUploaded {
        return apiHttpClient.put("v1/documents/$id/content") {
            contentType(ContentType.Application.OctetStream)
            setBody(bytes)
        }.body<ContentUploaded>()
    }
}