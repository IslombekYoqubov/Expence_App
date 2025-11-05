package uz.gita.expenceapp.domain.param.expenses

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class ExpenseParam(
    val id:Int,
    val categoryId:Int,
    val amount: Double,
    val description: String,
    val date: String
) : Parcelable