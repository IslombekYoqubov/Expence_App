package uz.gita.expenceapp.data.remote.models.response

import uz.gita.expenceapp.domain.param.expenses.ExpenseParam

data class ExpensesResponseItem(
    val id: Int? = null,
    val userId: Int? = null,
    val categoryId: Int? = null,
    val amount: Double? = null,
    val description: String? = null,
    val date: String? = null
)

fun ExpensesResponseItem.toExpenseParam(): ExpenseParam = ExpenseParam(
    id = id?:-1,
    categoryId = categoryId?:-1,
    amount = amount?:0.0,
    description = description?:"null",
    date = date?:"null"
)