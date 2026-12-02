package com.zhchmmx.welearn.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhchmmx.welearn.network.dto.AppwriteError
import com.zhchmmx.welearn.ui.model.User
import com.zhchmmx.welearn.service.AuthService
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch


class UserViewModel : ViewModel() {
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _errors = Channel<String>(Channel.BUFFERED)
    val errors = _errors.receiveAsFlow()


    fun login(username: String, password: String) {
        val authService = AuthService()
        _isLoading.value = true
        viewModelScope.launch {
            try {
                _user.value = authService.login(username, password)
            } catch (e: ClientRequestException) {
                val message = e.response.body<AppwriteError>()
                _errors.trySend(message.message)
            } finally {
                _isLoading.value = false
            }
        }
    }

}
