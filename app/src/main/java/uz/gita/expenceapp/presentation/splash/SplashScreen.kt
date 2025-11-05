package uz.gita.expenceapp.presentation.splash

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import uz.gita.expenceapp.R
import uz.gita.expenceapp.data.loca.pref.impl.AppPreferenceImpl

class SplashScreen : Fragment(R.layout.splash_screen) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val isLogin = AppPreferenceImpl.getInstance().getToken()
        if (isLogin == "") findNavController().navigate(R.id.action_splashScreen_to_registerScreen)
        else findNavController().navigate(R.id.action_splashScreen_to_homeScreen)
    }
}