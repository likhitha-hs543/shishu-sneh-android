package com.shishusneh.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Timestamp
import com.shishusneh.app.data.constants.MILESTONES_LIST
import com.shishusneh.app.data.constants.VACCINATION_SCHEDULE
import com.shishusneh.app.data.model.BabyProfile
import com.shishusneh.app.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Date

class OnboardingViewModel : ViewModel() {

    private val _submitting = MutableStateFlow(false)
    val submitting: StateFlow<Boolean> = _submitting.asStateFlow()

    private val _done = MutableStateFlow(false)
    val done: StateFlow<Boolean> = _done.asStateFlow()

    fun createProfile(userId: String, name: String, birthDate: Date, gender: String) {
        if (name.isBlank()) return
        _submitting.value = true
        viewModelScope.launch {
            try {
                val birthTs = Timestamp(birthDate)
                val profile = BabyProfile(name = name, birthDate = birthTs, gender = gender)

                // Build vaccinations
                val vaccinations = VACCINATION_SCHEDULE.map { v ->
                    val cal = Calendar.getInstance().apply {
                        time = birthDate
                        add(Calendar.WEEK_OF_YEAR, v.weeks)
                    }
                    mapOf(
                        "name" to v.name,
                        "disease" to v.disease,
                        "dueDate" to Timestamp(cal.time),
                        "completed" to false
                    )
                }

                // Build milestones
                val milestones = MILESTONES_LIST.map { m ->
                    mapOf(
                        "name" to m.name,
                        "category" to m.category,
                        "completed" to false
                    )
                }

                FirestoreRepository.setupNewProfile(userId, profile, vaccinations, milestones)
                _done.value = true
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _submitting.value = false
            }
        }
    }
}
