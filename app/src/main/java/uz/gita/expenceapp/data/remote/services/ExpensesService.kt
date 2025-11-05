package uz.gita.expenceapp.data.remote.services

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import uz.gita.expenceapp.data.remote.models.request.AddExpensesRequest
import uz.gita.expenceapp.data.remote.models.request.SignInRequest
import uz.gita.expenceapp.data.remote.models.request.SignUpRequest
import uz.gita.expenceapp.data.remote.models.request.UpdateExpensesRequest
import uz.gita.expenceapp.data.remote.models.response.AddExpensesResponse
import uz.gita.expenceapp.data.remote.models.response.CategoryItemResponse
import uz.gita.expenceapp.data.remote.models.response.DeleteExpenseResponse
import uz.gita.expenceapp.data.remote.models.response.ExpensesResponseItem
import uz.gita.expenceapp.data.remote.models.response.SignInResponse
import uz.gita.expenceapp.data.remote.models.response.SignUpResponse
import uz.gita.expenceapp.data.remote.models.response.UpdateExpensesResponse

interface ExpensesService {

    @GET("/categories")
    fun getCategories(): Call<List<CategoryItemResponse>>

    @POST("/signup")
    fun signUp(@Body request: SignUpRequest): Call<SignUpResponse>

    @POST("/login")
    fun signIn(@Body request: SignInRequest): Call<SignInResponse>


    @GET("/expenses")
    fun getExpenses(@Header("Authorization") token: String): Call<List<ExpensesResponseItem>>

    @DELETE("/expenses/{id}")
    fun deleteExpense(@Header("Authorization") token: String, @Path("id") expenseId:Int): Call<DeleteExpenseResponse>

    @POST("/expenses")
    fun addExpense(@Header("Authorization") token: String, @Body request: AddExpensesRequest): Call<AddExpensesResponse>

    @PUT("/expenses/{id}")
    fun updateExpense(@Header("Authorization") token: String, @Body request: UpdateExpensesRequest, @Path("id") expenseId:Int): Call<UpdateExpensesResponse>
}