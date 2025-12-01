package com.darwinyanmilaldabaramos.taskmanager

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.darwinyanmilaldabaramos.taskmanager.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TaskAdapter

    private val taskViewModel: TaskViewModel by viewModels {
        TaskViewModelFactory(TaskRepository(AppDB.getDatabase(this).taskDao()))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TaskAdapter { task -> deleteTask(task) } // callback para eliminar
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        taskViewModel.allTasks.observe(this, Observer { tasks ->
            tasks?.let { adapter.submitList(it) }
        })

        binding.buttonAdd.setOnClickListener {
            val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            val currentDate = sdf.format(Date())

            val newTask = Task(
                task_title = "Nueva Tarea",
                task_description = "Descripción de ejemplo",
                created_at = currentDate
            )
            taskViewModel.insert(newTask)
        }
    }

    // Funcion eliminar tarea
    private fun deleteTask(task: Task) {
        taskViewModel.delete(task)
    }
}






