package com.kana.todoapp1

import android.content.ClipData.Item
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.kana.todoapp1.databinding.ItemTodoDataCellBinding

class RecyclerViewAdapter: ListAdapter<TodoData, TodoDataViewHolder> (diffCallback){
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoDataViewHolder {
                val view = ItemTodoDataCellBinding.inflate(LayoutInflater.from(parent.context),parent,false)
                return TodoDataViewHolder(view)
                TODO("Not yet implemented")
        }

        override fun onBindViewHolder(holder: TodoDataViewHolder, position: Int) {
                val item = getItem(position)
                holder.binding.taskTextView.text = item.task
        }
        companion object {
                private val diffCallback = object : DiffUtil.ItemCallback<TodoData> () {

                        override fun areItemsTheSame(oldItem: TodoData, newItem: TodoData) =
                                oldItem.id == newItem.id

                        override fun areContentsTheSame(oldItem: TodoData, newItem: TodoData) =
                                oldItem == newItem
                }
        }
}

class TodoDataViewHolder (val binding:ItemTodoDataCellBinding) :
        RecyclerView.ViewHolder(binding.root)

class DayOfTheWeekAdapter(private val days: List<String>) : RecyclerView.Adapter<DayOfTheWeekAdapter.DayViewHolder>() {

        class DayViewHolder(private val binding: ItemDayoftheweekBinding) : RecyclerView.ViewHolder(binding.root) {
                fun bind(day: String) {
                        binding.dayTextOfWeek.text = day
                }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DayViewHolder {
                val binding = ItemDayoftheweekBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return DayViewHolder(binding)
        }


        override fun onBindViewHolder(holder: DayViewHolder, position: Int) {
                holder.bind(days[position])
        }

        override fun getItemCount(): Int = days.size

}
}