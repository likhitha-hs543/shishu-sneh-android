package com.shishusneh.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Timestamp
import com.shishusneh.app.data.model.WeightEntry
import com.shishusneh.app.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class GrowthViewModel : ViewModel() {

    private val _submitting = MutableStateFlow(false)
    val submitting: StateFlow<Boolean> = _submitting.asStateFlow()

    private val _success = MutableStateFlow(false)
    val success: StateFlow<Boolean> = _success.asStateFlow()

    fun addEntry(userId: String, weight: Double, height: Double?) {
        _submitting.value = true
        _success.value = false
        viewModelScope.launch {
            try {
                val entry = WeightEntry(
                    date = Timestamp.now(),
                    weight = weight,
                    height = height
                )
                FirestoreRepository.addGrowthEntry(userId, entry)
                _success.value = true
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _submitting.value = false
            }
        }
    }

    fun resetSuccess() { _success.value = false }
}
