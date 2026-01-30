package uz.uzautomotors.guest.feature.auth.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import uz.uzautomotors.guest.domain.identity.IdentityValidator
import javax.inject.Inject

data class AuthUiState(
    val input: String = "",
    val isValid: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {

    private val _input = MutableStateFlow("")
    val uiState: StateFlow<AuthUiState> =
        _input
            .map { text -> AuthUiState(input = text, isValid = IdentityValidator.isValid(text)) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AuthUiState())

    fun onInputChanged(value: String) {
        _input.value = value
    }

    fun submit(onSuccess: () -> Unit) {
        viewModelScope.launch {
            if (uiState.value.isValid) onSuccess()
        }
    }
}
