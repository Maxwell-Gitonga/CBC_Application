package com.example.cbc_point_deduction

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TeacherDashboardViewModel(private val repository: CbcRepository) : ViewModel() {

    // LiveData or StateFlow to hold the list of rules for the dropdown
    val rules: StateFlow<List<Ruleset>> = repository.getAllRules()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // Holds the state for the UI fields
    var studentId by mutableStateOf("")
    var selectedRule by mutableStateOf<Ruleset?>(null)
    var description by mutableStateOf("")

    // This function is called when the "Submit" button is clicked
    fun onSubmitConductRecord(teacherId: Int) {
        viewModelScope.launch {
            try {
                repository.submitConductRecord(
                    studentId = studentId.toInt(),
                    teacherId = teacherId,
                    ruleId = selectedRule!!.rule_ID,
                    description = description
                )
                // Handle success (e.g., show a toast)
            } catch (e: Exception) {
                // Handle error (e.g., student not found, rule not selected)
            }
        }
    }
}