package uz.gita.expenceapp.presentation.screens.home

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.expenceapp.R
import uz.gita.expenceapp.data.loca.pref.impl.AppPreferenceImpl
import uz.gita.expenceapp.data.remote.api.ApiClient
import uz.gita.expenceapp.data.remote.services.ExpensesService
import uz.gita.expenceapp.data.repository.ExpenseRepositoryImpl
import uz.gita.expenceapp.databinding.ScreenHomeBinding
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam
import uz.gita.expenceapp.domain.repository.ExpenseRepository
import uz.gita.expenceapp.presentation.adapters.ExpenseAdapter

class HomeScreen : Fragment(R.layout.screen_home) {
    private val binding by viewBinding(ScreenHomeBinding::bind)

    private val adapter by lazy { ExpenseAdapter() }
    private val viewModel = HomeViewModelImpl()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mainRv.adapter = adapter
        binding.mainRv.layoutManager = LinearLayoutManager(requireContext())
        viewModel.loadData()
        viewModel.emptyScreenLiveData.observe(viewLifecycleOwner){
            if (it) binding.emptyScreen.visibility = VISIBLE
            else binding.emptyScreen.visibility = GONE
        }
        viewModel.expensesLiveData.observe(viewLifecycleOwner){
            adapter.submitList(it)
        }
        adapter.setLongItemClickListener {
            showDeleteDialog(it)
        }
        adapter.setItemClickListener { data ->
            val bundle = Bundle()
            bundle.putParcelable("data", data)
            findNavController().navigate(R.id.action_homeScreen_to_editScreen2, bundle)
        }
        viewModel.openAddScreenLiveData.observe(viewLifecycleOwner){
            if (it != null){
                findNavController().navigate(R.id.action_homeScreen_to_addScreen)
            }
        }
        viewModel.messageLiveData.observe(viewLifecycleOwner){
            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
        }
        binding.mainAdd.setOnClickListener {
            viewModel.clickAdd()
        }
        binding.logOut.setOnClickListener {
            AppPreferenceImpl.getInstance().clearToken()
            findNavController().navigate(R.id.action_homeScreen_to_loginScreen)
        }
    }
    private fun showDeleteDialog(data: ExpenseParam) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Expense")
            .setMessage("Are you sure you want to delete this expense?")
            .setPositiveButton("Yes") { dialog, _ ->
                viewModel.deleteExpense(data)
                dialog.dismiss()
            }
            .setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
            .create()
            .show()
    }
}