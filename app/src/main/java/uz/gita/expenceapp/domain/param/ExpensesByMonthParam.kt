package uz.gita.expenceapp.domain.param

import uz.gita.expenceapp.domain.param.expenses.ExpenseParam

data class ExpensesByMonthParam(
    val month: String,
    val list: List<ExpenseParam>
)
