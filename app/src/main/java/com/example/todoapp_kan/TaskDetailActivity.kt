package com.example.todoapp_kan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class TaskDetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TASK_ID = "task_id"
        const val EXTRA_TASK_TITLE = "task_title"
        const val EXTRA_TASK_DESC = "task_desc"
        const val EXTRA_TASK_STATUS = "task_status"
        const val EXTRA_TASK_COMPLETED = "task_completed"
        const val RESULT_TASK_UPDATED = 2
    }

    private lateinit var etTitle: EditText
    private lateinit var etDesc: EditText
    private lateinit var tvStatus: TextView
    private lateinit var cbCompleted: CheckBox
    private lateinit var btnSave: Button
    private lateinit var btnDelete: Button
    private lateinit var btnCancel: Button

    private var taskId: Int = 0
    private var originalTitle: String = ""
    private var originalDesc: String = ""
    private var originalStatus: String = ""
    private var originalCompleted: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_detail)

        initViews()
        loadTaskData()
        setupListeners()
    }

    private fun initViews() {
        etTitle = findViewById(R.id.etTaskTitle)
        etDesc = findViewById(R.id.etTaskDesc)
        tvStatus = findViewById(R.id.tvTaskStatus)
        cbCompleted = findViewById(R.id.cbCompleted)
        btnSave = findViewById(R.id.btnSave)
        btnDelete = findViewById(R.id.btnDelete)
        btnCancel = findViewById(R.id.btnCancel)
    }

    private fun loadTaskData() {
        taskId = intent.getIntExtra(EXTRA_TASK_ID, 0)
        originalTitle = intent.getStringExtra(EXTRA_TASK_TITLE) ?: ""
        originalDesc = intent.getStringExtra(EXTRA_TASK_DESC) ?: ""
        originalStatus = intent.getStringExtra(EXTRA_TASK_STATUS) ?: "Активна"
        originalCompleted = intent.getBooleanExtra(EXTRA_TASK_COMPLETED, false)

        etTitle.setText(originalTitle)
        etDesc.setText(originalDesc)
        tvStatus.text = "Статус: $originalStatus"
        cbCompleted.isChecked = originalCompleted
    }

    private fun setupListeners() {
        // Обработка изменения чекбокса
        cbCompleted.setOnCheckedChangeListener { _, isChecked ->
            val newStatus = if (isChecked) "Выполнена" else "Активна"
            tvStatus.text = "Статус: $newStatus"
        }

        // Сохранение изменений
        btnSave.setOnClickListener {
            saveTask()
        }

        // Удаление задачи
        btnDelete.setOnClickListener {
            deleteTask()
        }

        // Отмена
        btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun saveTask() {
        val newTitle = etTitle.text.toString().trim()
        if (newTitle.isEmpty()) {
            etTitle.error = "Введите название задачи"
            return
        }

        val newDesc = etDesc.text.toString().trim()
        val isCompleted = cbCompleted.isChecked
        val newStatus = if (isCompleted) "Выполнена" else "Активна"

        val resultIntent = Intent().apply {
            putExtra(EXTRA_TASK_ID, taskId)
            putExtra(EXTRA_TASK_TITLE, newTitle)
            putExtra(EXTRA_TASK_DESC, newDesc)
            putExtra(EXTRA_TASK_STATUS, newStatus)
            putExtra(EXTRA_TASK_COMPLETED, isCompleted)
        }

        setResult(RESULT_TASK_UPDATED, resultIntent)
        finish()
    }

    private fun deleteTask() {
        AlertDialog.Builder(this)
            .setTitle("Удаление задачи")
            .setMessage("Вы уверены, что хотите удалить задачу \"${etTitle.text}\"?")
            .setPositiveButton("Удалить") { _, _ ->
                val resultIntent = Intent().apply {
                    putExtra(EXTRA_TASK_ID, taskId)
                    putExtra("delete_task", true)
                }
                setResult(RESULT_TASK_UPDATED, resultIntent)
                finish()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}