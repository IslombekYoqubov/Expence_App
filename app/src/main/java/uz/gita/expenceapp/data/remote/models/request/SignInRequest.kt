package uz.gita.expenceapp.data.remote.models.request

import uz.gita.expenceapp.domain.param.auth.SignInParam

data class SignInRequest(
    val username: String,
    val password: String
)


fun SignInParam.toRequest() : SignInRequest = SignInRequest(username = userName, password = password)