package com.example.cbc_point_deduction.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cbc_point_deduction.CbcRepository
import com.example.cbc_point_deduction.Student
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// UI state for Student Login
data class StudentLoginUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val loggedInStudent: Student? = null
)

class StudentLoginViewModel(
    private val repository: CbcRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StudentLoginUiState())
    val uiState: StateFlow<StudentLoginUiState> = _uiState

    /**
     * Attempts to login a student using student ID and password
     */
    fun login(studentId: String, password: String) {
        // Simple validation
        if (studentId.isBlank() || password.isBlank()) {
            _uiState.value = StudentLoginUiState(error = "Please provide both ID and password.")
            return
        }

        viewModelScope.launch {
            _uiState.value = StudentLoginUiState(isLoading = true)
            try {
                val student: Student? = repository.loginStudent(studentId, password)
                if (student != null) {
                    _uiState.value = StudentLoginUiState(loggedInStudent = student)
                } else {
                    _uiState.value = StudentLoginUiState(error = "Invalid ID or password.")
                }
            } catch (e: Exception) {
                _uiState.value = StudentLoginUiState(error = "Login failed: ${e.localizedMessage}")
            }
        }
    }

    /**
     * Clears the logged-in student and any error messages
     * Useful after navigation to prevent re-navigation
     */
    fun clearLoginState() {
        _uiState.value = StudentLoginUiState()
    }

    /**
     * Clears only the error message (optional helper)
     */
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
