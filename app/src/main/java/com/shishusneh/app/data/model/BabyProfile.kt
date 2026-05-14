package com.shishusneh.app.data.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId

data class BabyProfile(
    @DocumentId val id: String = "",
    val name: String = "",
    val birthDate: Timestamp = Timestamp.now(),
    val gender: String = "boy"
)
