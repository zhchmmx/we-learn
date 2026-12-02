package com.zhchmmx.welearn.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhchmmx.welearn.service.DocumentService
import com.zhchmmx.welearn.ui.model.Document
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

data class DocumentUiState(
    val documents: List<Document> = emptyList(),
    val uploadingDocuments: List<Document> = emptyList(),
    val isLoading: Boolean = false
)

class DocumentViewModel : ViewModel() {

    private val _errors = Channel<String>(Channel.BUFFERED)
    val errors = _errors.receiveAsFlow()

    private val documentService = DocumentService()

    var state by mutableStateOf(DocumentUiState())
        private set

    init {
        refresh()
    }

    fun refresh() {
        state = state.copy(isLoading = true)
        viewModelScope.launch {
            try {
                val documents = documentService.list()
                state = state.copy(
                    documents = documents
                )
            } catch (e: Exception) {
                throw e //TODO Specify exception
            }
            finally {
                state = state.copy(isLoading = false)
            }
        }
    }
}