package com.example.simplebluetoothchat.application

import android.app.Application

@HiltAndroidApp
class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
    }
}