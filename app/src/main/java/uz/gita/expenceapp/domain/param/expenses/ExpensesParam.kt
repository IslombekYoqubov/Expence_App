package uz.gita.expenceapp.domain.param.expenses

data class ExpensesParam(
    val isSuccess: Boolean,
    val message: String,
    val data: List<ExpenseParam>
)