package uz.gita.expenceapp.presentation.screens.login

import androidx.lifecycle.LiveData

interface LoginScreenViewModel {
    val emailErrorLiveData : LiveData<String>
    val passwordErrorLiveData : LiveData<String>
    val openMainScreenViewModel : LiveData<Unit?>
    val openRegisterScreen : LiveData<Unit?>
    fun clickCheck(email : String, password : String)
    fun clickOpenRegisterScreen()
}