package com.shishusneh.app.data.repository

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.toObject
import com.shishusneh.app.data.constants.FIRESTORE_DATABASE_ID
import com.shishusneh.app.data.model.BabyProfile
import com.shishusneh.app.data.model.Milestone
import com.shishusneh.app.data.model.Vaccination
import com.shishusneh.app.data.model.WeightEntry
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

object FirestoreRepository {

    private val db: FirebaseFirestore by lazy {
        FirebaseFirestore.getInstance(
            com.google.firebase.FirebaseApp.getInstance(),
            FIRESTORE_DATABASE_ID
        )
    }

    // ---------- Profile ----------
    fun profileFlow(userId: String): Flow<BabyProfile?> = callbackFlow {
        val ref = db.document("users/$userId/profile/main")
        val sub = ref.addSnapshotListener { snap, err ->
            if (err != null) { close(err); return@addSnapshotListener }
            trySend(snap?.toObject<BabyProfile>())
        }
        awaitClose { sub.remove() }
    }

    suspend fun saveProfile(userId: String, profile: BabyProfile) {
        db.document("users/$userId/profile/main").set(profile).await()
    }

    // ---------- Growth ----------
    fun growthFlow(userId: String): Flow<List<WeightEntry>> = callbackFlow {
        val ref = db.collection("users/$userId/growth")
            .orderBy("date", Query.Direction.ASCENDING)
        val sub = ref.addSnapshotListener { snap, err ->
            if (err != null) { close(err); return@addSnapshotListener }
            val list = snap?.documents?.mapNotNull { it.toObject<WeightEntry>() } ?: emptyList()
            trySend(list)
        }
        awaitClose { sub.remove() }
    }

    suspend fun addGrowthEntry(userId: String, entry: WeightEntry) {
        db.collection("users/$userId/growth").add(entry).await()
    }

    // ---------- Vaccinations ----------
    fun vaccinationsFlow(userId: String): Flow<List<Vaccination>> = callbackFlow {
        val ref = db.collection("users/$userId/vaccinations")
            .orderBy("dueDate", Query.Direction.ASCENDING)
        val sub = ref.addSnapshotListener { snap, err ->
            if (err != null) { close(err); return@addSnapshotListener }
            val list = snap?.documents?.mapNotNull { it.toObject<Vaccination>() } ?: emptyList()
            trySend(list)
        }
        awaitClose { sub.remove() }
    }

    suspend fun updateVaccination(userId: String, vacId: String, completed: Boolean) {
        val updates = if (completed) {
            mapOf("completed" to true, "completedAt" to Timestamp.now())
        } else {
            mapOf("completed" to false, "completedAt" to null)
        }
        db.document("users/$userId/vaccinations/$vacId").update(updates).await()
    }

    // ---------- Milestones ----------
    fun milestonesFlow(userId: String): Flow<List<Milestone>> = callbackFlow {
        val ref = db.collection("users/$userId/milestones")
        val sub = ref.addSnapshotListener { snap, err ->
            if (err != null) { close(err); return@addSnapshotListener }
            val list = snap?.documents?.mapNotNull { it.toObject<Milestone>() } ?: emptyList()
            trySend(list)
        }
        awaitClose { sub.remove() }
    }

    suspend fun updateMilestone(userId: String, milId: String, completed: Boolean) {
        val updates = if (completed) {
            mapOf("completed" to true, "completedAt" to Timestamp.now())
        } else {
            mapOf("completed" to false, "completedAt" to null)
        }
        db.document("users/$userId/milestones/$milId").update(updates).await()
    }

    // ---------- Batch: Initial Setup ----------
    suspend fun setupNewProfile(
        userId: String,
        profile: BabyProfile,
        vaccinations: List<Map<String, Any>>,
        milestones: List<Map<String, Any>>
    ) {
        val batch = db.batch()
        batch.set(db.document("users/$userId/profile/main"), profile)
        vaccinations.forEach { v ->
            batch.set(db.collection("users/$userId/vaccinations").document(), v)
        }
        milestones.forEach { m ->
            batch.set(db.collection("users/$userId/milestones").document(), m)
        }
        batch.commit().await()
    }
}
