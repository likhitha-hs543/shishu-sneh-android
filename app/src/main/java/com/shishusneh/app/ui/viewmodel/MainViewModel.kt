package com.shishusneh.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.shishusneh.app.data.model.BabyProfile
import com.shishusneh.app.data.model.Milestone
import com.shishusneh.app.data.model.Vaccination
import com.shishusneh.app.data.model.WeightEntry
import com.shishusneh.app.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

sealed class AuthState {
    object Loading : AuthState()
    data class Ready(val userId: String) : AuthState()
    object Error : AuthState()
}

class MainViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private val _profile = MutableStateFlow<BabyProfile?>(null)
    val profile: StateFlow<BabyProfile?> = _profile.asStateFlow()

    private val _profileLoading = MutableStateFlow(true)
    val profileLoading: StateFlow<Boolean> = _profileLoading.asStateFlow()

    private val _growthData = MutableStateFlow<List<WeightEntry>>(emptyList())
    val growthData: StateFlow<List<WeightEntry>> = _growthData.asStateFlow()

    private val _vaccinations = MutableStateFlow<List<Vaccination>>(emptyList())
    val vaccinations: StateFlow<List<Vaccination>> = _vaccinations.asStateFlow()

    private val _milestones = MutableStateFlow<List<Milestone>>(emptyList())
    val milestones: StateFlow<List<Milestone>> = _milestones.asStateFlow()

    init {
        signInAnonymously()
    }

    private fun signInAnonymously() {
        viewModelScope.launch {
            try {
                // Reuse existing anonymous session if already signed in
                val existing = auth.currentUser
                val userId = if (existing != null) {
                    existing.uid
                } else {
                    val result = auth.signInAnonymously().await()
                    result.user!!.uid
                }
                _authState.value = AuthState.Ready(userId)
                loadUserData(userId)
            } catch (e: Exception) {
                e.printStackTrace()
                _authState.value = AuthState.Error
            }
        }
    }

    private fun loadUserData(userId: String) {
        viewModelScope.launch {
            FirestoreRepository.profileFlow(userId).collect { p ->
                _profile.value = p
                _profileLoading.value = false
            }
        }
        viewModelScope.launch {
            FirestoreRepository.growthFlow(userId).collect { _growthData.value = it }
        }
        viewModelScope.launch {
            FirestoreRepository.vaccinationsFlow(userId).collect { _vaccinations.value = it }
        }
        viewModelScope.launch {
            FirestoreRepository.milestonesFlow(userId).collect { _milestones.value = it }
        }
    }
}
