package uz.gita.expenceapp.domain.repository

import uz.gita.expenceapp.data.remote.models.request.AddExpensesRequest
import uz.gita.expenceapp.data.remote.models.request.UpdateExpensesRequest
import uz.gita.expenceapp.data.remote.models.response.AddExpensesResponse
import uz.gita.expenceapp.domain.param.auth.SignInParam
import uz.gita.expenceapp.domain.param.auth.SignInResponseParam
import uz.gita.expenceapp.domain.param.auth.SignUpParam
import uz.gita.expenceapp.domain.param.auth.SignUpResponseParam
import uz.gita.expenceapp.domain.param.expenses.CategoriesParam
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam
import uz.gita.expenceapp.domain.param.expenses.ExpensesParam

interface ExpenseRepository {
    fun signUp(signUpParam: SignUpParam,onResult:(SignUpResponseParam)-> Unit)
    fun signIn(signInParam: SignInParam,onResult:(SignInResponseParam)-> Unit)
    fun getCategories(onResult:(CategoriesParam)-> Unit)

    fun getExpenses(onResult: (ExpensesParam) -> Unit)
    fun deleteExpense(data : ExpenseParam, onResult: (String) -> Unit)
    fun editExpense(data : ExpenseParam, onResult: (String) -> Unit)
    fun addExpense(data : AddExpensesRequest, onResult: (String) -> Unit)
}