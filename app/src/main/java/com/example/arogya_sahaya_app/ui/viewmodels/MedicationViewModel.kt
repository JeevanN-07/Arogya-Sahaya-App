package com.example.arogya_sahaya_app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.arogya_sahaya_app.data.models.Medication
import com.example.arogya_sahaya_app.data.repository.MedicationRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

sealed class MedicationState {
    object Idle : MedicationState()
    object Loading : MedicationState()
    object Success : MedicationState()
    data class Error(val message: String) : MedicationState()
}

class MedicationViewModel : ViewModel() {
    private val repository = MedicationRepository()
    private val auth = FirebaseAuth.getInstance()

    private val _medications = MutableStateFlow<List<Medication>>(emptyList())
    val medications: StateFlow<List<Medication>> = _medications.asStateFlow()

    private val _actionState = MutableStateFlow<MedicationState>(MedicationState.Idle)
    val actionState: StateFlow<MedicationState> = _actionState.asStateFlow()

    init {
        fetchMedications()
    }

    private fun fetchMedications() {
        val uid = auth.currentUser?.uid
        if (uid != null) {
            viewModelScope.launch {
                repository.getMedicationsStream(uid).collect { meds ->
                    _medications.value = meds
                }
            }
        }
    }

    fun addMedication(medicineName: String, dosage: String, reminderTime: String, frequency: String, notes: String) {
        val uid = auth.currentUser?.uid
        if (uid == null) {
            _actionState.value = MedicationState.Error("User not authenticated")
            return
        }

        if (medicineName.isBlank() || dosage.isBlank() || reminderTime.isBlank()) {
            _actionState.value = MedicationState.Error("Please fill in required fields")
            return
        }

        _actionState.value = MedicationState.Loading

        val newMed = Medication(
            uid = uid,
            medicineName = medicineName,
            dosage = dosage,
            reminderTime = reminderTime,
            frequency = frequency,
            notes = notes,
            isTaken = false,
            takenAt = null
        )

        viewModelScope.launch {
            val result = repository.addMedication(newMed)
            if (result.isSuccess) {
                _actionState.value = MedicationState.Success
            } else {
                _actionState.value = MedicationState.Error(result.exceptionOrNull()?.message ?: "Failed to add medication")
            }
        }
    }

    fun markAsTaken(medicationId: String) {
        viewModelScope.launch {
            val updates = mapOf(
                "isTaken" to true,
                "takenAt" to System.currentTimeMillis()
            )
            repository.updateMedication(medicationId, updates)
        }
    }

    fun snoozeMedication(medicationId: String, currentReminderTime: String) {
        // Simple logic to add 10 mins to a time string like "08:00 AM"
        val format = SimpleDateFormat("hh:mm a", Locale.getDefault())
        try {
            val date = format.parse(currentReminderTime)
            if (date != null) {
                val calendar = Calendar.getInstance()
                calendar.time = date
                calendar.add(Calendar.MINUTE, 10)
                val newTimeStr = format.format(calendar.time)

                viewModelScope.launch {
                    val updates = mapOf("reminderTime" to newTimeStr)
                    repository.updateMedication(medicationId, updates)
                    // TODO: Reschedule local notification alarm manager here
                }
            }
        } catch (e: Exception) {
            _actionState.value = MedicationState.Error("Failed to parse time for snooze")
        }
    }

    fun resetActionState() {
        _actionState.value = MedicationState.Idle
    }
}
