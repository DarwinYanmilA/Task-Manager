package com.darwinyanmilaldabaramos.taskmanager

class TaskRepository(private val taskDao: TaskDAO) {
    val allTasks = taskDao.getAllTasks()
    suspend fun insert(task: Task) = taskDao.insert(task)
    suspend fun update(task: Task) = taskDao.update(task)
    suspend fun delete(task: Task) = taskDao.delete(task)
}
