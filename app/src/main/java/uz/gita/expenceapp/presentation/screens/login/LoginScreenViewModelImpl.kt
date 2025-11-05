package uz.gita.expenceapp.presentation.screens.login

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import uz.gita.expenceapp.data.remote.api.ApiClient
import uz.gita.expenceapp.data.remote.services.ExpensesService
import uz.gita.expenceapp.data.repository.ExpenseRepositoryImpl
import uz.gita.expenceapp.domain.param.auth.SignInParam
import uz.gita.expenceapp.domain.repository.ExpenseRepository

class LoginScreenViewModelImpl : ViewModel(), LoginScreenViewModel{
    private val api = ApiClient.retrofit.create(ExpensesService::class.java)
    private val repository : ExpenseRepository = ExpenseRepositoryImpl.getInstance(api)
    override val emailErrorLiveData = MutableLiveData<String>()
    override val passwordErrorLiveData = MutableLiveData<String>()
    override val openMainScreenViewModel = MutableLiveData<Unit?>()
    override val openRegisterScreen = MutableLiveData<Unit?>()

    override fun clickCheck(email: String, password: String) {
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
        repository.signIn(SignInParam(email, password), ){ (isSuccess, message) ->
            if (isSuccess){
                openMainScreenViewModel.value = Unit
                openMainScreenViewModel.value = null
                Log.d("TTT", "Login bo'ldi !!")
            } else emailErrorLiveData.value = message
        }
    }
    override fun clickOpenRegisterScreen() {
        openRegisterScreen.value = Unit
    }
}