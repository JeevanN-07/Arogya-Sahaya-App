package com.example.arogya_sahaya_app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arogya_sahaya_app.data.models.UserProfile
import com.example.arogya_sahaya_app.data.repository.UserRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ProfileSetupState {
    object Idle : ProfileSetupState()
    object Loading : ProfileSetupState()
    object Success : ProfileSetupState()
    data class Error(val message: String) : ProfileSetupState()
}

class ProfileSetupViewModel : ViewModel() {
    private val repository = UserRepository()
    private val auth = FirebaseAuth.getInstance()

    private val _setupState = MutableStateFlow<ProfileSetupState>(ProfileSetupState.Idle)
    val setupState: StateFlow<ProfileSetupState> = _setupState.asStateFlow()
    
    private val _existingProfile = MutableStateFlow<UserProfile?>(null)
    val existingProfile: StateFlow<UserProfile?> = _existingProfile.asStateFlow()

    init {
        fetchExistingProfile()
    }
    
    private fun fetchExistingProfile() {
        val uid = auth.currentUser?.uid
        if (uid != null) {
            viewModelScope.launch {
                repository.getUserProfileStream(uid).collect { profile ->
                    _existingProfile.value = profile
                }
            }
        }
    }

    fun saveProfile(name: String, phone: String, bloodGroup: String, age: String, gender: String, allergies: String) {
        val currentUser = auth.currentUser
        if (currentUser == null) {
            _setupState.value = ProfileSetupState.Error("User not authenticated")
            return
        }

        if (name.isBlank() || phone.isBlank() || age.isBlank() || gender.isBlank()) {
            _setupState.value = ProfileSetupState.Error("Please fill in all required fields")
            return
        }

        _setupState.value = ProfileSetupState.Loading

        val profile = UserProfile(
            uid = currentUser.uid,
            name = name,
            email = currentUser.email ?: "",
            phone = phone,
            bloodGroup = bloodGroup,
            age = age,
            gender = gender,
            allergies = allergies
        )

        viewModelScope.launch {
            val result = repository.saveUserProfile(profile)
            if (result.isSuccess) {
                _setupState.value = ProfileSetupState.Success
            } else {
                _setupState.value = ProfileSetupState.Error(
                    result.exceptionOrNull()?.message ?: "Failed to save profile"
                )
            }
        }
    }

    fun resetState() {
        _setupState.value = ProfileSetupState.Idle
    }
}
