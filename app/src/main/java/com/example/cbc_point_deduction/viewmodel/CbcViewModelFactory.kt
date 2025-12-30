package com.example.cbc_point_deduction.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cbc_point_deduction.CbcRepository

class CbcViewModelFactory(
    private val repository: CbcRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Expect viewmodels to have a single-constructor(CbcRepository) if they need it
        val ctor = try {
            modelClass.getConstructor(CbcRepository::class.java)
        } catch (e: NoSuchMethodException) {
            null
        }

        return if (ctor != null) {
            ctor.newInstance(repository) as T
        } else {
            // fallback to default constructor
            modelClass.newInstance() as T
        }
    }
}
