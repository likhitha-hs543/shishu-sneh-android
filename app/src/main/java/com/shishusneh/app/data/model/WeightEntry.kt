package com.shishusneh.app.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class WeightEntry(
    @DocumentId val id: String = "",
    val date: Timestamp = Timestamp.now(),
    val weight: Double = 0.0,
    val height: Double? = null
)
