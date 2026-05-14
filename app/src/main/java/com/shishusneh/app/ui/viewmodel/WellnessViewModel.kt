package com.shishusneh.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shishusneh.app.data.repository.FirestoreRepository
import kotlinx.coroutines.launch

class WellnessViewModel : ViewModel() {

    fun toggleVaccination(userId: String, vacId: String, currentCompleted: Boolean) {
        viewModelScope.launch {
            try {
                FirestoreRepository.updateVaccination(userId, vacId, !currentCompleted)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun toggleMilestone(userId: String, milId: String, currentCompleted: Boolean) {
        viewModelScope.launch {
            try {
                FirestoreRepository.updateMilestone(userId, milId, !currentCompleted)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
