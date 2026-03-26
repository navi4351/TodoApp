package com.example.todoapp_kan

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val database = TaskDatabase.getDatabase(application)
    private val taskDao = database.taskDao()

    val tasks: Flow<List<Task>> = taskDao.getAllTasks()

    fun addTask(title: String, desc: String = "", status: String = "Активна") {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val newTask = Task(
                    title = title,
                    desc = desc,
                    status = status,
                    isCompleted = false
                )
                taskDao.insert(newTask)
            }
        }
    }

    fun updateTask(id: Int, title: String, desc: String, status: String, isCompleted: Boolean) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val updatedTask = Task(
                    id = id,
                    title = title,
                    desc = desc,
                    status = status,
                    isCompleted = isCompleted
                )
                taskDao.update(updatedTask)
            }
        }
    }

    fun deleteTaskById(id: Int) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                taskDao.deleteById(id)
            }
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                taskDao.delete(task)
            }
        }
    }

    fun updateTaskCompletion(task: Task, isCompleted: Boolean) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                val newStatus = if (isCompleted) "Выполнена" else "Активна"
                val updatedTask = task.copy(
                    isCompleted = isCompleted,
                    status = newStatus
                )
                taskDao.update(updatedTask)
            }
        }
    }
}