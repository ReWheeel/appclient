package org.app.rewheel

import android.app.Application
import org.app.rewheel.serviceImpl.AndroidContext

class ReWheelApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AndroidContext.applicationContext = this
    }
}