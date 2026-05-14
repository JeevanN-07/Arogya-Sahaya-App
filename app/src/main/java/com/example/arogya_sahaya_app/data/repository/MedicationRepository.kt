package com.example.arogya_sahaya_app.data.repository

import com.example.arogya_sahaya_app.data.models.Medication
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class MedicationRepository {
    private val firestore = FirebaseFirestore.getInstance()

    fun getMedicationsStream(uid: String): Flow<List<Medication>> = callbackFlow {
        val listenerRegistration = firestore.collection("medications")
            .whereEqualTo("uid", uid)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val medications = snapshot.documents.mapNotNull { it.toObject(Medication::class.java) }
                    // Sort by time or other criteria if needed here
                    trySend(medications)
                } else {
                    trySend(emptyList())
                }
            }
        awaitClose { listenerRegistration.remove() }
    }

    suspend fun addMedication(medication: Medication): Result<Unit> {
        return try {
            val documentRef = firestore.collection("medications").document()
            val medicationWithId = medication.copy(id = documentRef.id)
            documentRef.set(medicationWithId).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateMedication(medicationId: String, updates: Map<String, Any>): Result<Unit> {
        return try {
            firestore.collection("medications").document(medicationId).update(updates).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
