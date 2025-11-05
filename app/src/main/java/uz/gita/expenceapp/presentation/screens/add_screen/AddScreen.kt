package uz.gita.expenceapp.presentation.screens.add_screen

import android.app.AlertDialog
import android.icu.util.Calendar
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.addCallback
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.datepicker.MaterialDatePicker
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.expenceapp.R
import uz.gita.expenceapp.data.remote.models.request.AddExpensesRequest
import uz.gita.expenceapp.databinding.ScreenAddBinding
import uz.gita.expenceapp.utils.CategoryUtil
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class AddScreen : Fragment(R.layout.screen_add) {
    private val binding by viewBinding(ScreenAddBinding::bind)
    private val viewModel : AddViewModel = AddViewModelImpl()
    private var categoryId = 1
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        load()
        loadActions()
        viewModel.toastLiveData.observe(viewLifecycleOwner){
            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
        }
        viewModel.priceErrorLiveData.observe(viewLifecycleOwner){
            binding.dataTxt.error = it
        }
        viewModel.descriptionErrorLiveData.observe(viewLifecycleOwner){
            binding.descriptionEditText.error = it
        }
        viewModel.categoryLiveData.observe(viewLifecycleOwner){
            categoryId = it
            binding.imgCategory.setImageResource(CategoryUtil.getImageById(it))
        }
        binding.addScreenBack.setOnClickListener {
            viewModel.clickBack()
        }
        viewModel.backLiveData.observe(viewLifecycleOwner){
            findNavController().popBackStack()
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner) {
            findNavController().popBackStack()
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    private fun load(){
        binding.dataTxt.text = getTodayDate()
    }
    private fun loadActions(){
        binding.data.setOnClickListener {
            val dataPicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select a date")
                .build()
            dataPicker.show(parentFragmentManager, "dataPicker")
            dataPicker.addOnPositiveButtonClickListener { dateInMillis ->
                val calendar = Calendar.getInstance()
                calendar.timeInMillis = dateInMillis
                val day = calendar.get(Calendar.DAY_OF_MONTH)
                val month = calendar.get(Calendar.MONTH) + 1
                val year = calendar.get(Calendar.YEAR)
                binding.dataTxt.text = "${day/10}${day%10}-${month/10}${month%10}-$year"
            }
        }
        binding.addExpense.setOnClickListener {
            Log.d("TTT", "onViewCreated: ${binding.dataTxt.text}")
            viewModel.addExpense(AddExpensesRequest(categoryId, binding.priceEditText.text.toString().toDoubleOrNull()?:0.0, binding.descriptionEditText.text.toString(), binding.dataTxt.text.toString()))
        }
        binding.categories.setOnClickListener {
            showCategories()
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    private fun getTodayDate(): String {
        val today = LocalDate.now()
        val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
        return today.format(formatter)
    }
    private fun showCategories(){
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.categories_dialog, null)
        val gridLayout = dialogView.findViewById<GridLayout>(R.id.gridLayout)
        val dialog = AlertDialog.Builder(requireContext())
            .setTitle("Rasmlar")
            .setView(dialogView)
            .setPositiveButton("OK", null)
            .create()
        repeat(5) { index ->
            val imageView = ImageView(requireContext())
            val params = GridLayout.LayoutParams()
            val marginInDp = 4
            val scale = resources.displayMetrics.density
            val marginInPx = (marginInDp * scale).toInt()
            params.width = 200
            params.height = 200
            params.setMargins(marginInPx, marginInPx, marginInPx, marginInPx)
            imageView.layoutParams = params
            imageView.setImageResource(CategoryUtil.getImageById(index))
            imageView.scaleType = ImageView.ScaleType.CENTER_CROP
            imageView.setOnClickListener {
                viewModel.clickCategory(index)
                dialog.dismiss()
            }
            gridLayout.addView(imageView)
        }
        dialog.show()
    }
}