package uz.gita.expenceapp.domain.param.expenses

data class CategoriesParam (
    val isSuccess: Boolean,
    val message: String,
    val data: List<CategoryParam>
)