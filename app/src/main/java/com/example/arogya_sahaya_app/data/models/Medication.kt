package com.example.arogya_sahaya_app.data.models

data class Medication(
    val id: String = "",
    val uid: String = "",
    val medicineName: String = "",
    val dosage: String = "",
    val reminderTime: String = "",
    val frequency: String = "",
    val notes: String = "",
    val isTaken: Boolean = false,
    val takenAt: Long? = null
)
