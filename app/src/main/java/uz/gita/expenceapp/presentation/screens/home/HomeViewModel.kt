package uz.gita.expenceapp.presentation.screens.home

import androidx.lifecycle.LiveData
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam

interface HomeViewModel {
    val expensesLiveData : LiveData<List<ExpenseParam>>
    val emptyScreenLiveData : LiveData<Boolean>
    val openAddScreenLiveData : LiveData<Unit?>
    val messageLiveData : LiveData<String>
    fun loadData()
    fun clickAdd()
    fun deleteExpense(data : ExpenseParam)
}