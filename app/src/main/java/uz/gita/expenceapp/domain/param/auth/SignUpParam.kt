package uz.gita.expenceapp.domain.param.auth

data class SignUpParam(
    val userName: String,
    val password: String,
    val confirmPassword: String
)
