package uz.gita.expenceapp.presentation.screens.register

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import uz.gita.expenceapp.data.remote.api.ApiClient
import uz.gita.expenceapp.data.remote.services.ExpensesService
import uz.gita.expenceapp.data.repository.ExpenseRepositoryImpl
import uz.gita.expenceapp.domain.param.auth.SignUpParam
import uz.gita.expenceapp.domain.repository.ExpenseRepository

class RegisterViewModelImpl : ViewModel(), RegisterViewModel {
    private val api = ApiClient.retrofit.create(ExpensesService::class.java)
    private val repository : ExpenseRepository = ExpenseRepositoryImpl.getInstance(api)
    override val emailErrorLiveData = MutableLiveData<String>()
    override val passwordErrorLiveData = MutableLiveData<String>()
    override val confirmPasswordErrorLiveData = MutableLiveData<String>()
    override val openMainScreenViewModel = MutableLiveData<Unit?>()
    override val openLoginScreen = MutableLiveData<Unit?>()

    override fun clickCheck(email: String, password: String, confirmPassword: String) {
        if(email.isBlank()){
            emailErrorLiveData.value = "Name is not empty"
            return
        }
        if(email.length < 3){
            emailErrorLiveData.value = "Name length is > 3"
            return
        }

        if(password.isBlank()){
            passwordErrorLiveData.value = "Password is not empty"
            return
        }
        if(password.length < 6){
            passwordErrorLiveData.value = "Password length > 6"
            return
        }
        if (confirmPassword != password){
            confirmPasswordErrorLiveData.value = "The confirmation password is incorrect."
            return
        }
        repository.signUp(SignUpParam(email, password, confirmPassword), { signUpResponseParam ->
            if (signUpResponseParam.isSuccess){
                openLoginScreen.value = Unit
                openLoginScreen.value = null
            }
        })
    }

    override fun clickOpenLoginScreen() {
        openLoginScreen.value = Unit
        openLoginScreen.value = null
    }
}