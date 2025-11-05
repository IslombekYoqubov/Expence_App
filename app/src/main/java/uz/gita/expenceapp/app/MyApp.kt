package uz.gita.expenceapp.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import uz.gita.expenceapp.data.loca.pref.impl.AppPreferenceImpl
@HiltAndroidApp
class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppPreferenceImpl.init(this)
    }
}