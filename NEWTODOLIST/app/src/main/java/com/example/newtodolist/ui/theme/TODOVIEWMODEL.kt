package com.example.newtodolist.ui.theme

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ToDoViewModel : ViewModel() {

    private var nextId = 0

    val taskList = mutableStateListOf<Task>()

    fun addTask(body: String) {
        if (body.isNotBlank()) {
            taskList.add(Task(id = nextId++, body = body))
        }
    }

    fun deleteTask(task: Task) {
        taskList.remove(task)
    }

    fun moveTask(task: Task) {
        taskList.remove(task)
        taskList.add(task)
    }

    fun toggleTaskCompleted(task: Task) {
        val index = taskList.indexOf(task)
        if (index != -1) {
            taskList[index] = task.copy(completed = !task.completed)
        }
    }

    fun uncheckAllTasks() {
        taskList.replaceAll { it.copy(completed = false) }
    }

    fun deleteCompletedTasks() {
        taskList.removeAll { it.completed }
    }

    fun populateTaskList() {
        val samples = listOf("Buy groceries", "Walk the dog", "Do laundry", "Read a book", "Write code")
        samples.forEach { addTask(it) }
    }
}