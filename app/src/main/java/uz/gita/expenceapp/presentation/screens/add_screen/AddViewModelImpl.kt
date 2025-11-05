package uz.gita.expenceapp.presentation.screens.add_screen

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import uz.gita.expenceapp.data.remote.api.ApiClient
import uz.gita.expenceapp.data.remote.models.request.AddExpensesRequest
import uz.gita.expenceapp.data.remote.models.request.UpdateExpensesRequest
import uz.gita.expenceapp.data.remote.services.ExpensesService
import uz.gita.expenceapp.data.repository.ExpenseRepositoryImpl
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam
import uz.gita.expenceapp.domain.repository.ExpenseRepository


class AddViewModelImpl : ViewModel(), AddViewModel {
    private val api = ApiClient.retrofit.create(ExpensesService::class.java)
    private val repository : ExpenseRepository = ExpenseRepositoryImpl.getInstance(api)
    override val priceErrorLiveData = MutableLiveData<String>()
    override val toastLiveData = MutableLiveData<String?>()
    override val categoryLiveData = MutableLiveData<Int>()
    override val backLiveData = MutableLiveData<Unit>()
    override val descriptionErrorLiveData = MutableLiveData<String>()

    override fun addExpense(data: AddExpensesRequest) {
        if ((data.amount?.toInt() ?: 0) <= 0.0){
            priceErrorLiveData.value = "Price > 0"
            return
        }
        if ((data.description?:"").isBlank()){
            descriptionErrorLiveData.value = "Description not be blank"
            return
        }
        if ((data.description?:"").length < 6){
            descriptionErrorLiveData.value = "Description length > 5"
            return
        }
        repository.addExpense(data){
            if (it == "Success") {
                backLiveData.value = Unit
            }
            toastLiveData.value = it
        }
    }

    override fun clickCategory(id: Int) {
        categoryLiveData.value = id
    }

    override fun clickBack() {
        backLiveData.value = Unit
    }

    override fun editExpense(data: ExpenseParam) {
        Log.d("TTT", "onViewCreated: ${data.id}")
        if (data.amount.toInt() <= 0.0){
            priceErrorLiveData.value = "Price > 0"
            return
        }
        if (data.description.isBlank()){
            descriptionErrorLiveData.value = "Description not be blank"
            return
        }
        if (data.description.length < 6){
            descriptionErrorLiveData.value = "Description length > 5"
            return
        }
        Log.d("TTT", "editExpense: ${data}")
        repository.editExpense(data){
            toastLiveData.value = it
        }
    }
}