package au.vu.nit3213.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import au.vu.nit3213.data.Repository
import au.vu.nit3213.data.ServiceLocator
import com.google.gson.JsonObject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {
    private val repo = Repository(ServiceLocator.api)

    private val _state = MutableStateFlow<DashState>(DashState.Loading)
    val state = _state.asStateFlow()

    fun load(keypass: String) {
        _state.value = DashState.Loading
        viewModelScope.launch {
            try {
                val resp = repo.dashboard(keypass)
                _state.value = DashState.Data(resp.entities, resp.entityTotal)
            } catch (e: Exception) {
                _state.value = DashState.Error(e.message ?: "Failed to load dashboard")
            }
        }
    }
}

sealed class DashState {
    data object Loading : DashState()
    data class Data(val entities: List<JsonObject>, val total: Int) : DashState()
    data class Error(val message: String) : DashState()
}