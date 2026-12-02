package com.zhchmmx.welearn.service

import com.zhchmmx.welearn.network.repository.DocumentRepository
import com.zhchmmx.welearn.ui.model.Document

class DocumentService {
    private val documentRepository = DocumentRepository()

    suspend fun list() = documentRepository.list().map {
        Document(
            id = it.id,
            type = it.type,
            title = it.title,
            uploadStatus = it.upload_status,
            lastOpenedAt = it.last_opened_at
        )
    }

    suspend fun upload(title: String, bytes: ByteArray,type: String){
        val created = documentRepository.create(title, type)
        documentRepository.uploadContent(created.id, bytes)
    }
}