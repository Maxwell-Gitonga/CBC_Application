package com.example.cbc_point_deduction.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cbc_point_deduction.CbcRepository
import com.example.cbc_point_deduction.Ruleset
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class SubmissionUiState(
    val isSubmitting: Boolean = false,
    val successMessage: String? = null,
    val error: String? = null
)

class TeacherDashboardViewModel(private val repository: CbcRepository) : ViewModel() {

    private val _submissionState = MutableStateFlow(SubmissionUiState())
    val submissionState: StateFlow<SubmissionUiState> = _submissionState

    private val _rules = MutableStateFlow<List<Ruleset>>(emptyList())
    val rules = _rules

    init {
        loadRules()
    }

    private fun loadRules() {
        viewModelScope.launch {
            try {
                val r = repository.getRulesets() // adjust if return type differs
                _rules.value = r
            } catch (e: Exception) {
                // keep rules empty and let UI show a message if needed
            }
        }
    }

    fun submitConduct(
        studentIdText: String,
        ruleId: Int?,
        description: String
    ) {
        viewModelScope.launch {
            _submissionState.value = SubmissionUiState(isSubmitting = true)
            try {
                // validate
                if (studentIdText.isBlank() || ruleId == null) {
                    _submissionState.value = SubmissionUiState(error = "Fill all required fields.")
                    return@launch
                }
                val studentId = studentIdText.toIntOrNull()
                if (studentId == null) {
                    _submissionState.value = SubmissionUiState(error = "Student ID must be a number.")
                    return@launch
                }

                val success = repository.submitConductRecord(studentId, ruleId, description)
                if (success) {
                    _submissionState.value = SubmissionUiState(successMessage = "Record submitted successfully.")
                } else {
                    _submissionState.value = SubmissionUiState(error = "Failed to submit record.")
                }
            } catch (e: Exception) {
                _submissionState.value = SubmissionUiState(error = "An error occurred: ${e.localizedMessage}")
            }
        }
    }

    fun clear() {
        _submissionState.value = SubmissionUiState()
    }
}
