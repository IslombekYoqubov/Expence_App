package uz.gita.expenceapp.data.repository

import android.util.Log
import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import uz.gita.expenceapp.data.loca.pref.AppPreference
import uz.gita.expenceapp.data.loca.pref.impl.AppPreferenceImpl
import uz.gita.expenceapp.data.remote.models.request.AddExpensesRequest
import uz.gita.expenceapp.data.remote.models.request.UpdateExpensesRequest
import uz.gita.expenceapp.data.remote.models.request.toRequest
import uz.gita.expenceapp.data.remote.models.request.toUpdate
import uz.gita.expenceapp.data.remote.models.response.AddExpensesResponse
import uz.gita.expenceapp.data.remote.models.response.DeleteExpenseResponse
import uz.gita.expenceapp.data.remote.models.response.ErrorResponse
import uz.gita.expenceapp.data.remote.models.response.ExpensesResponseItem
import uz.gita.expenceapp.data.remote.models.response.SignInResponse
import uz.gita.expenceapp.data.remote.models.response.SignUpResponse
import uz.gita.expenceapp.data.remote.models.response.UpdateExpensesResponse
import uz.gita.expenceapp.data.remote.models.response.toExpenseParam
import uz.gita.expenceapp.data.remote.services.ExpensesService
import uz.gita.expenceapp.domain.param.auth.SignInParam
import uz.gita.expenceapp.domain.param.auth.SignInResponseParam
import uz.gita.expenceapp.domain.param.auth.SignUpParam
import uz.gita.expenceapp.domain.param.auth.SignUpResponseParam
import uz.gita.expenceapp.domain.param.expenses.CategoriesParam
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam
import uz.gita.expenceapp.domain.param.expenses.ExpensesParam
import uz.gita.expenceapp.domain.repository.ExpenseRepository

class ExpenseRepositoryImpl private constructor(private val api: ExpensesService) : ExpenseRepository {
    private val appPref : AppPreference = AppPreferenceImpl.getInstance()
    companion object {
        private var instance: ExpenseRepository? = null

        fun getInstance(api: ExpensesService): ExpenseRepository {
            if (instance == null) {
                instance = ExpenseRepositoryImpl(api)
            }

            return instance!!
        }
    }

    override fun signUp(
        signUpParam: SignUpParam,
        onResult: (SignUpResponseParam) -> Unit
    ) {
        api.signUp(signUpParam.toRequest()).enqueue(object : Callback<SignUpResponse> {
            override fun onResponse(
                call: Call<SignUpResponse?>,
                response: Response<SignUpResponse?>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    onResult(
                        SignUpResponseParam(
                            isSuccess = true,
                            message = response.body()!!.message ?: "Success!"
                        )
                    )
                } else {
                    val error = Gson().fromJson(
                        response.errorBody()?.string() ?: """{"message":${response.message()}}""",
                        ErrorResponse::class.java
                    )
                    onResult(
                        SignUpResponseParam(
                            isSuccess = false,
                            message = error.message ?: "Unknown"
                        )
                    )
                }
            }

            override fun onFailure(
                call: Call<SignUpResponse?>,
                t: Throwable
            ) {
                onResult(
                    SignUpResponseParam(
                        isSuccess = false,
                        message = t.message.toString()
                    )
                )
            }

        })
    }

    override fun signIn(
        signInParam: SignInParam,
        onResult: (SignInResponseParam) -> Unit
    ) {
        api.signIn(signInParam.toRequest()).enqueue(object : Callback<SignInResponse>{
            override fun onResponse(
                call: Call<SignInResponse?>,
                response: Response<SignInResponse?>
            ) {
                if (response.isSuccessful && response.body() != null){
                    appPref.setToken(response.body()?.token?:"")
                    onResult(
                        SignInResponseParam(
                            isSuccess = true,
                            message = "Success!"
                        )
                    )
                } else {
                    val error = Gson().fromJson(
                        response.errorBody()?.string() ?: """{"message":${response.message()}}""",
                        ErrorResponse::class.java
                    )
                    onResult(
                        SignInResponseParam(
                            isSuccess = false,
                            message = error.message ?: "Unknown"
                        )
                    )
                }
            }

            override fun onFailure(call: Call<SignInResponse?>, t: Throwable) {
                onResult(
                    SignInResponseParam(
                        isSuccess = false,
                        message = t.message.toString()
                    )
                )
            }
        })
    }

    override fun getCategories(onResult: (CategoriesParam) -> Unit) {

    }

    override fun getExpenses(onResult: (ExpensesParam) -> Unit) {
        api.getExpenses("Bearer ${appPref.getToken()}").enqueue(object : Callback<List<ExpensesResponseItem>> {
            override fun onResponse(
                call: Call<List<ExpensesResponseItem>?>,
                response: Response<List<ExpensesResponseItem>?>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    onResult(
                        ExpensesParam(
                            isSuccess = true,
                            data = response.body()!!.map { it.toExpenseParam() },
                            message = ""
                        )
                    )
                } else {
                    val error = Gson().fromJson(
                        response.errorBody()?.string() ?: """{"message":${response.message()}}""",
                        ErrorResponse::class.java
                    )
                    onResult(
                        ExpensesParam(
                            isSuccess = false,
                            data = emptyList(),
                            message = error.message ?: "Unknown"
                        )
                    )
                }
            }

            override fun onFailure(
                call: Call<List<ExpensesResponseItem>?>,
                t: Throwable
            ) {
                onResult(
                    ExpensesParam(
                        isSuccess = false,
                        data = emptyList(),
                        message = t.message.toString()
                    )
                )
            }

        })
    }

    override fun deleteExpense(data: ExpenseParam, onResult: (String) -> Unit) {
        api.deleteExpense("Bearer ${appPref.getToken()}",data.id).enqueue(object : Callback<DeleteExpenseResponse>{
            override fun onResponse(
                call: Call<DeleteExpenseResponse?>,
                response: Response<DeleteExpenseResponse?>
            ) {
                if (response.isSuccessful && response.body() != null){
                    onResult.invoke(response.body()?.message.toString())
                } else {
                    val error = Gson().fromJson(
                        response.errorBody()?.string() ?: """{"message":${response.message()}}""",
                        ErrorResponse::class.java
                    )
                    onResult.invoke(error.message.toString())
                }
            }

            override fun onFailure(call: Call<DeleteExpenseResponse?>, t: Throwable) {
                onResult.invoke(t.message.toString())
            }
        })
    }

    override fun editExpense(request: ExpenseParam, onResult: (String) -> Unit) {
        api.updateExpense("Bearer ${appPref.getToken()}", request.toUpdate(), request.id)
            .enqueue(object : Callback<UpdateExpensesResponse> {
                override fun onResponse(
                    call: Call<UpdateExpensesResponse?>,
                    response: Response<UpdateExpensesResponse?>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        onResult("Success")
                    } else {
                        try {
                            val errorBody = response.errorBody()?.string()
                            if (!errorBody.isNullOrEmpty()) {
                                val error = Gson().fromJson(errorBody, ErrorResponse::class.java)
                                onResult(error?.message ?: "Unknown server error")
                            } else {
                                onResult("Unknown error: ${response.message()}")
                            }
                        } catch (e: Exception) {
                            onResult("Error parsing response: ${e.message}")
                        }
                    }
                }

                override fun onFailure(call: Call<UpdateExpensesResponse?>, t: Throwable) {
                    onResult("Network failure: ${t.message}")
                }
            })
    }

    override fun addExpense(data: AddExpensesRequest, onResult: (String) -> Unit) {
        api.addExpense("Bearer ${appPref.getToken()}",data).enqueue(object : Callback<AddExpensesResponse>{
            override fun onResponse(
                call: Call<AddExpensesResponse?>,
                response: Response<AddExpensesResponse?>
            ) {
                if (response.isSuccessful && response.body() != null){
                    onResult.invoke("Success")
                } else {
                    val error = Gson().fromJson(
                        response.errorBody()?.string() ?: """{"message":${response.message()}}""",
                        ErrorResponse::class.java
                    )
                    onResult.invoke(error.message.toString())
                }
            }

            override fun onFailure(call: Call<AddExpensesResponse?>, t: Throwable) {
                onResult.invoke(t.message.toString())
            }
        })
    }
}