package uz.gita.expenceapp.data.remote.models.request

import uz.gita.expenceapp.domain.param.auth.SignUpParam

data class SignUpRequest(
    val username: String,
    val password: String
)

fun SignUpParam.toRequest(): SignUpRequest = SignUpRequest(username = userName, password = password)
