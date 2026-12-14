package com.example.dorm.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("dorm-offline-door", "engine ready=$ok ($message)") }
    }
}
