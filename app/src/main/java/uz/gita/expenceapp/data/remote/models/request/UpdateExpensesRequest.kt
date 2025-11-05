package uz.gita.expenceapp.data.remote.models.request

import uz.gita.expenceapp.domain.param.expenses.ExpenseParam

data class UpdateExpensesRequest(
    val categoryId:Int? = null,
    val amount: Double? = null,
    val description: String? = null,
    val date: String? = null
)

fun ExpenseParam.toUpdate() : UpdateExpensesRequest = UpdateExpensesRequest(categoryId = this.categoryId, amount = this.amount,
    description = this.description, date = this.date)
