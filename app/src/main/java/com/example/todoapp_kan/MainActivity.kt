package com.example.todoapp_kan

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: TaskViewModel
    private lateinit var adapter: TaskAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAddTask: FloatingActionButton

    private val ADD_TASK_REQUEST_CODE = 1

    // Регистрация для получения результата редактирования
    private val editTaskLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            if (data != null) {
                val taskId = data.getIntExtra("task_id", 0)
                val isDelete = data.getBooleanExtra("delete_task", false)

                if (isDelete) {
                    // Удаление
                    viewModel.deleteTaskById(taskId)
                    Toast.makeText(this, "Задача удалена", Toast.LENGTH_SHORT).show()
                } else {
                    // Обновление
                    val title = data.getStringExtra("task_title") ?: ""
                    val desc = data.getStringExtra("task_desc") ?: ""
                    val status = data.getStringExtra("task_status") ?: "Активна"
                    val isCompleted = data.getBooleanExtra("task_completed", false)

                    viewModel.updateTask(taskId, title, desc, status, isCompleted)
                    Toast.makeText(this, "Задача обновлена", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewTasks)
        fabAddTask = findViewById(R.id.fabAddTask)

        viewModel = ViewModelProvider(this)[TaskViewModel::class.java]

        // Настройка адаптера
        adapter = TaskAdapter(
            tasks = emptyList(),
            onTaskChecked = { task, isChecked ->
                viewModel.updateTaskCompletion(task, isChecked)
            },
            onTaskClick = { task ->
                // Открываем экран редактирования
                val intent = Intent(this, TaskDetailActivity::class.java).apply {
                    putExtra("task_id", task.id)
                    putExtra("task_title", task.title)
                    putExtra("task_desc", task.desc)
                    putExtra("task_status", task.status)
                    putExtra("task_completed", task.isCompleted)
                }
                editTaskLauncher.launch(intent)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Наблюдение за задачами
        lifecycleScope.launch {
            viewModel.tasks.collect { tasks ->
                adapter.updateTasks(tasks)
            }
        }

        // Добавление задачи
        fabAddTask.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            startActivityForResult(intent, ADD_TASK_REQUEST_CODE)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == ADD_TASK_REQUEST_CODE && resultCode == RESULT_OK) {
            val taskTitle = data?.getStringExtra("task_title")
            val taskDesc = data?.getStringExtra("task_desc") ?: ""

            if (!taskTitle.isNullOrBlank()) {
                viewModel.addTask(taskTitle, taskDesc)
                Toast.makeText(this, "Задача добавлена", Toast.LENGTH_SHORT).show()
            }
        }
    }
}