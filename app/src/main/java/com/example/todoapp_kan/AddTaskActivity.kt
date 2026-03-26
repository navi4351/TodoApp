package com.example.todoapp_kan

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddTaskActivity : AppCompatActivity() {

    private lateinit var etTaskTitle: EditText
    private lateinit var etTaskDesc: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        etTaskTitle = findViewById(R.id.etTaskTitle)
        etTaskDesc = findViewById(R.id.etTaskDesc)
        btnSave = findViewById(R.id.btnSave)
        btnCancel = findViewById(R.id.btnCancel)

        btnSave.setOnClickListener {
            val title = etTaskTitle.text.toString().trim()
            val desc = etTaskDesc.text.toString().trim()

            if (title.isNotEmpty()) {
                val intent = Intent()
                intent.putExtra("task_title", title)
                intent.putExtra("task_desc", desc)
                setResult(Activity.RESULT_OK, intent)
                finish()
            } else {
                etTaskTitle.error = "Введите название задачи"
            }
        }

        btnCancel.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }
}