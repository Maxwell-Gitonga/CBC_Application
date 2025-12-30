package com.example.cbc_point_deduction.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cbc_point_deduction.CbcRepository
import com.example.cbc_point_deduction.StudentWithConductRecords
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StudentDashboardUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val studentData: StudentWithConductRecords? = null
)

class StudentDashboardViewModel(private val repository: CbcRepository) : ViewModel() {

    // Use .asStateFlow() to expose a read-only version to the UI.
    private val _uiState = MutableStateFlow(StudentDashboardUiState())
    val uiState: StateFlow<StudentDashboardUiState> = _uiState.asStateFlow()

    /**
     * Load full student dashboard data. Accepts studentId (Int).
     */
    fun loadStudentData(studentId: Int) {
        viewModelScope.launch {
            // Use .update for safe, atomic state updates.
            _uiState.update { it.copy(isLoading = true) }
            try {
                val data = repository.getStudentDashboard(studentId)
                _uiState.update {
                    it.copy(
                        isLoading = false, // FIX: Set isLoading to false on success.
                        studentData = data,
                        error = null // Clear any previous errors.
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false, // FIX: Set isLoading to false on failure.
                        error = "Failed to load data: ${e.localizedMessage}"
                    )
                }
            }
        }
    }
}
