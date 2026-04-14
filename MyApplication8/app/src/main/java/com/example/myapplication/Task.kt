package com.example.myapplication

data class Task(
    val id: Int,
    val body: String,
    val completed: Boolean = false
)