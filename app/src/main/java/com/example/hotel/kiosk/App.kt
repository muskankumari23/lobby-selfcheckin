package com.example.hotel.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("lobby-selfcheckin", "engine ready=$ok ($message)") }
    }
}
