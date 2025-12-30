package com.example.cbc_point_deduction.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cbc_point_deduction.CbcRepository
import com.example.cbc_point_deduction.Student
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class StudentLoginUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val loggedInStudent: Student? = null
)

class StudentLoginViewModel(private val repository: CbcRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(StudentLoginUiState())
    val uiState: StateFlow<StudentLoginUiState> = _uiState

    /**
     * Attempts to login a student with text id (could be string or numeric).
     * Adjust repository method name/params if different in your repository.
     */
    fun login(studentIdText: String, password: String) {
        if (studentIdText.isBlank() || password.isBlank()) {
            _uiState.value = StudentLoginUiState(error = "Please provide both ID and password.")
            return
        }

        viewModelScope.launch {
            _uiState.value = StudentLoginUiState(isLoading = true)
            try {
                // Example repository call — update to the actual signature
                val student: Student? = repository.loginStudent(studentIdText, password)
                if (student != null) {
                    _uiState.value = StudentLoginUiState(loggedInStudent = student)
                } else {
                    _uiState.value = StudentLoginUiState(error = "Invalid ID or password.")
                }
            } catch (e: Exception) {
                _uiState.value = StudentLoginUiState(error = "An error occurred: ${e.localizedMessage}")
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
