package com.shishusneh.app

import android.app.Application
import com.google.firebase.FirebaseApp

class ShishuSnehApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
