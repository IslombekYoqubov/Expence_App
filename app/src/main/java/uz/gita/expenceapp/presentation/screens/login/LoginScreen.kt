package uz.gita.expenceapp.presentation.screens.login

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.expenceapp.R
import uz.gita.expenceapp.databinding.LoginScreenBinding

class LoginScreen : Fragment(R.layout.login_screen) {
    private val viewBinding by viewBinding(LoginScreenBinding::bind)
    private val viewModel : LoginScreenViewModel = LoginScreenViewModelImpl()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.passwordErrorLiveData.observe(viewLifecycleOwner){
            viewBinding.loginPassword.error = it
        }
        viewModel.emailErrorLiveData.observe(viewLifecycleOwner){
            viewBinding.loginEmail.error = it
        }
        viewModel.openMainScreenViewModel.observe(viewLifecycleOwner){
            if(it != null){
                findNavController().navigate(R.id.action_loginScreen_to_homeScreen)
            }
        }
        viewModel.openRegisterScreen.observe(viewLifecycleOwner){
            if (it != null){
                findNavController().navigate(R.id.action_loginScreen_to_registerScreen)
            }
        }
        viewBinding.secondScreenStart.setOnClickListener {
            viewModel.clickCheck(viewBinding.loginEmail.text.toString(), viewBinding.loginPassword.text.toString())
        }
        viewBinding.royxatdanOtish.setOnClickListener {
            viewModel.clickOpenRegisterScreen()
        }
    }
}