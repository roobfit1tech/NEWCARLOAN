package com.example.myapplication.todolistapp

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.Task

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

    /** Moves a task to the bottom of the list (swipe left action). */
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

    /** Unchecks all tasks (top bar button). */
    fun uncheckAllTasks() {
        taskList.replaceAll { it.copy(completed = false) }
    }

    /** Deletes all completed tasks (top bar button). */
    fun deleteCompletedTasks() {
        taskList.removeAll { it.completed }
    }

    /** Pre-populates the list with sample tasks (the + button). */
    fun populateTaskList() {
        val samples = listOf("Buy groceries", "Walk the dog", "Do laundry", "Read a book", "Write code")
        samples.forEach { addTask(it) }
    }
}