package com.shishusneh.app.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Vaccination(
    @DocumentId val id: String = "",
    val name: String = "",
    val disease: String = "",
    val dueDate: Timestamp = Timestamp.now(),
    val completed: Boolean = false,
    val completedAt: Timestamp? = null
)
