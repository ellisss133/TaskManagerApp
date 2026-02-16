package com.example.taskmanagerapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.compose.runtime.mutableStateListOf


class MainFragment : Fragment() {

    private val tasks = mutableStateListOf(
        TaskAdapter.Task("Сделать лабу"),
        TaskAdapter.Task("Прочитать документацию")
    )

    private lateinit var taskAdapter: TaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_main, container, false)

        // RecyclerView
        val recyclerView = view.findViewById<RecyclerView>(R.id.taskRecyclerView)
        taskAdapter = TaskAdapter(tasks)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = taskAdapter

        // ComposeView для суммарной статистики (вставляем Compose внутри XML)
        val composeView = view.findViewById<ComposeView>(R.id.compose_view)

        // Функция для обновления статистики в Compose
        fun updateSummary() {
            composeView.setContent {
                TaskSummaryCompose(tasks) {
                    taskAdapter.removeDoneTasks()
                    updateSummary()
                }
            }
        }
        updateSummary()

        // Добавление новой задачи через диалог
        view.findViewById<Button>(R.id.addTaskButton).setOnClickListener {
            val editText = EditText(requireContext())
            AlertDialog.Builder(requireContext())
                .setTitle("Новая задача")
                .setView(editText)
                .setPositiveButton("Добавить") { _, _ ->
                    val taskName = editText.text.toString().trim()
                    if (taskName.isNotEmpty()) {
                        taskAdapter.addTask(TaskAdapter.Task(taskName))
                        updateSummary()
                    }
                }
                .setNegativeButton("Отмена", null)
                .show()
        }

        return view
    }
}
