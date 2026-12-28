package pl.romanski.headpilot;

import android.app.Application
import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
class HeadPilotApp : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
