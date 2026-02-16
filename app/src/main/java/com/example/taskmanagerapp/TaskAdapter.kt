package com.example.taskmanagerapp

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(private val tasks: MutableList<Task>) :
    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class Task(
        val title: String,
        val isDone: MutableState<Boolean> = mutableStateOf(false)
    )

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleText: TextView = itemView.findViewById(R.id.taskNameTextView)
        val doneCheckBox: CheckBox = itemView.findViewById(R.id.taskDoneCheckBox)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.titleText.text = task.title

        holder.doneCheckBox.setOnCheckedChangeListener(null)
        holder.doneCheckBox.isChecked = task.isDone.value
        holder.doneCheckBox.setOnCheckedChangeListener { _, isChecked ->
            task.isDone.value = isChecked
        }
    }

    override fun getItemCount(): Int = tasks.size

    fun addTask(task: Task) {
        tasks.add(task)
        notifyItemInserted(tasks.size - 1)
    }

    fun removeDoneTasks() {
        tasks.removeAll { it.isDone.value }
        notifyDataSetChanged()
    }
}
