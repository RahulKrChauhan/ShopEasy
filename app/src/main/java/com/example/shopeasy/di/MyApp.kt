package com.example.shopeasy.di

import android.app.Application
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.HiltAndroidApp
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@HiltAndroidApp
class MyApp : Application(){

    override fun onCreate() {
        super.onCreate()
        // Initialize firebase
        FirebaseApp.initializeApp(this)

    }

}