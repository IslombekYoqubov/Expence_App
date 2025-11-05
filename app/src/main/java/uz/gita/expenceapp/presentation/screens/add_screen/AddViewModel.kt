package uz.gita.expenceapp.presentation.screens.add_screen

import androidx.lifecycle.LiveData
import uz.gita.expenceapp.data.remote.models.request.AddExpensesRequest
import uz.gita.expenceapp.data.remote.models.request.UpdateExpensesRequest
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam

interface AddViewModel {
    val priceErrorLiveData : LiveData<String>
    val descriptionErrorLiveData : LiveData<String>
    val toastLiveData : LiveData<String?>
    val categoryLiveData : LiveData<Int>
    val backLiveData : LiveData<Unit>
    fun addExpense(data : AddExpensesRequest)
    fun clickCategory(id : Int)
    fun clickBack()
    fun editExpense(data: ExpenseParam)
}