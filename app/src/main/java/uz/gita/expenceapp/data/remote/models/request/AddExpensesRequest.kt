package uz.gita.expenceapp.data.remote.models.request

data class AddExpensesRequest(
    val categoryId:Int? = null,
    val amount: Double? = null,
    val description: String? = null,
    val date: String? = null
)
