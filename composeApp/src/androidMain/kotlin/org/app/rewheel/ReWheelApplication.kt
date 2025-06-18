package org.app.rewheel

import android.app.Application
import org.app.rewheel.data.AppContainer

class ReWheelApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppContainer.init(this)
    }
}
