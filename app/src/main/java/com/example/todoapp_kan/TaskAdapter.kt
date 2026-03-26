package com.example.todoapp_kan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private var tasks: List<Task>,
    private val onTaskChecked: (Task, Boolean) -> Unit,
    private val onTaskClick: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardView)
        val tvTaskTitle: TextView = itemView.findViewById(R.id.tvTaskTitle)
        val tvTaskDesc: TextView = itemView.findViewById(R.id.tvTaskDesc)
        val tvTaskStatus: TextView = itemView.findViewById(R.id.tvTaskStatus)
        val cbCompleted: CheckBox = itemView.findViewById(R.id.cbCompleted)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.task_item, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]

        holder.tvTaskTitle.text = task.title
        holder.tvTaskDesc.text = task.desc
        holder.tvTaskStatus.text = "Статус: ${task.status}"
        holder.cbCompleted.isChecked = task.isCompleted

        // Обработка чекбокса
        holder.cbCompleted.setOnCheckedChangeListener(null)
        holder.cbCompleted.setOnCheckedChangeListener { _, isChecked ->
            onTaskChecked(task, isChecked)
        }

        // Обработка нажатия на карточку
        holder.cardView.setOnClickListener {
            onTaskClick(task)
        }

        // Закрашиваем выполненную задачу
        val alpha = if (task.isCompleted) 0.5f else 1.0f
        holder.tvTaskTitle.alpha = alpha
        holder.tvTaskDesc.alpha = alpha
        holder.tvTaskStatus.alpha = alpha
    }

    override fun getItemCount(): Int = tasks.size

    fun updateTasks(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}