package com.android.cloudflow

import android.app.Application
import com.google.firebase.Firebase
import com.google.firebase.appcheck.appCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory

class CloudFlowApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // Initialize Firebase App Check Debug Provider
        Firebase.appCheck.installAppCheckProviderFactory(
            DebugAppCheckProviderFactory.getInstance()
        )
        
        // Add additional SDK initializations here as needed
    }
}
