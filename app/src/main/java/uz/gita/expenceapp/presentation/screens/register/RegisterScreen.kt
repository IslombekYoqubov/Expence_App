package uz.gita.expenceapp.presentation.screens.register

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.expenceapp.R
import uz.gita.expenceapp.databinding.RegisterScreenBinding

class RegisterScreen : Fragment(R.layout.register_screen) {
    private val viewBinding by viewBinding(RegisterScreenBinding::bind)
    private val viewModel : RegisterViewModel = RegisterViewModelImpl()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.passwordErrorLiveData.observe(viewLifecycleOwner){
            viewBinding.registerPassword.error = it
        }
        viewModel.emailErrorLiveData.observe(viewLifecycleOwner){
            viewBinding.registerEmail.error = it
        }
        viewModel.openMainScreenViewModel.observe(viewLifecycleOwner){
            if(it != null){
                findNavController().navigate(R.id.action_registerScreen_to_loginScreen)
            }
        }
        viewModel.openLoginScreen.observe(viewLifecycleOwner){
            if (it != null){
                findNavController().navigate(R.id.action_registerScreen_to_loginScreen)
            }
        }
        viewModel.confirmPasswordErrorLiveData.observe(viewLifecycleOwner){
            viewBinding.registerPasswordConfirm.error = it
        }
        viewBinding.secondScreenStart.setOnClickListener {
            viewModel.clickCheck(viewBinding.registerEmail.text.toString(), viewBinding.registerPassword.text.toString(), viewBinding.registerPasswordConfirm.text.toString())
        }
        viewBinding.openLoginScreen.setOnClickListener {
            viewModel.clickOpenLoginScreen()
        }
    }
}