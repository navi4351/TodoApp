package com.example.todoapp_kan

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val desc: String = "",
    val status: String = "Активна",
    val isCompleted: Boolean = false
)