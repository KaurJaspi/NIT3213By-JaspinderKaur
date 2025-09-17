package au.vu.nit3213.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import au.vu.nit3213.data.Repository
import au.vu.nit3213.data.ServiceLocator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    private val repo = Repository(ServiceLocator.api)

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state = _state.asStateFlow()

    fun login(campus: String, username: String, password: String) {
        _state.value = LoginState.Loading
        viewModelScope.launch {
            try {
                val resp = repo.login(campus, username, password)
                _state.value = LoginState.Success(resp.keypass)
            } catch (e: Exception) {
                _state.value = LoginState.Error(e.message ?: "Login failed")
            }
        }
    }
}

sealed class LoginState {
    data object Idle : LoginState()
    data object Loading : LoginState()
    data class Success(val keypass: String) : LoginState()
    data class Error(val message: String) : LoginState()
}