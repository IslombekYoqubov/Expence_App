package uz.gita.expenceapp.presentation.screens.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import uz.gita.expenceapp.data.remote.api.ApiClient
import uz.gita.expenceapp.data.remote.services.ExpensesService
import uz.gita.expenceapp.data.repository.ExpenseRepositoryImpl
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam
import uz.gita.expenceapp.domain.repository.ExpenseRepository

class HomeViewModelImpl : ViewModel(), HomeViewModel {
    private val api = ApiClient.retrofit.create(ExpensesService::class.java)
    private val repository: ExpenseRepository = ExpenseRepositoryImpl.getInstance(api)
    override val expensesLiveData = MutableLiveData<List<ExpenseParam>>()
    override val emptyScreenLiveData = MutableLiveData<Boolean>()
    override val openAddScreenLiveData = MutableLiveData<Unit?>()
    override val messageLiveData = MutableLiveData<String>()

    override fun loadData() {
        repository.getExpenses { (isSuccess, message, data) ->
            emptyScreenLiveData.value = data.isEmpty()
            if (isSuccess){
                expensesLiveData.value = data
            }
        }
    }

    override fun clickAdd() {
        openAddScreenLiveData.value = Unit
        openAddScreenLiveData.value = null
    }

    override fun deleteExpense(data: ExpenseParam) {
        repository.deleteExpense(data){
            messageLiveData.value = it
            loadData()
        }
    }
}