package com.shishusneh.app.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class Milestone(
    @DocumentId val id: String = "",
    val name: String = "",
    val category: String = "",
    val completed: Boolean = false,
    val completedAt: Timestamp? = null
)
