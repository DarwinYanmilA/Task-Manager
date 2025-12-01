package com.darwinyanmilaldabaramos.taskmanager

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val task_title: String,
    val task_description: String,
    val created_at: String,
    val is_completed: Boolean = false
)

