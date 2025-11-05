package uz.gita.expenceapp.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import uz.gita.expenceapp.R
import uz.gita.expenceapp.databinding.ItemExpenseBinding
import uz.gita.expenceapp.domain.param.expenses.ExpenseParam
import uz.gita.expenceapp.utils.CategoryUtil

class ExpenseAdapter : ListAdapter<ExpenseParam, ExpenseAdapter.ViewHolder>(DiffCallback) {

    companion object DiffCallback : DiffUtil.ItemCallback<ExpenseParam>() {
        override fun areItemsTheSame(oldItem: ExpenseParam, newItem: ExpenseParam): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: ExpenseParam, newItem: ExpenseParam): Boolean =
            oldItem == newItem
    }

    inner class ViewHolder(private val binding: ItemExpenseBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ExpenseParam) {
            binding.tvDesc.text = item.description
            binding.tvAmount.text = item.amount.toInt().toString()
            binding.itemImgView.setImageResource(CategoryUtil.getImageById(item.categoryId))
            binding.root.setOnClickListener { onItemClick?.invoke(item) }
            binding.root.setOnLongClickListener { onLongItemClick?.invoke(item)
                true}
        }
    }

    private var onItemClick: ((ExpenseParam) -> Unit)? = null
    private var onLongItemClick: ((ExpenseParam) -> Unit)? = null
    fun setItemClickListener(block: (ExpenseParam) -> Unit) {
        onItemClick = block
    }

    fun setLongItemClickListener(block: (ExpenseParam) -> Unit) {
        onLongItemClick = block
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemExpenseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

