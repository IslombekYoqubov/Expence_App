package uz.gita.expenceapp.presentation.screens

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.expenceapp.R
import uz.gita.expenceapp.databinding.ScreenProfileBinding

class ProfileScreen : Fragment(R.layout.screen_profile) {
    private val binding by viewBinding(ScreenProfileBinding::bind)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

    }
}