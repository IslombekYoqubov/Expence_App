package uz.gita.expenceapp.presentation.screens.register

import androidx.lifecycle.LiveData

interface RegisterViewModel {
    val emailErrorLiveData : LiveData<String>
    val passwordErrorLiveData : LiveData<String>
    val confirmPasswordErrorLiveData : LiveData<String>
    val openMainScreenViewModel : LiveData<Unit?>
    val openLoginScreen : LiveData<Unit?>
    fun clickCheck(email : String, password : String, confirmPassword : String)
    fun clickOpenLoginScreen()
}