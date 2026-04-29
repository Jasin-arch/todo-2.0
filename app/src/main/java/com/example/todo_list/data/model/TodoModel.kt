package com.example.todo_list.data.model

data class TodoModel(
    val id: Int? = null,
    val createdAt: Long? = null,
    val title: String = "",
    val description: String = "",
    val media: String = "",
    val isComplete: Boolean = false,
    val dueDate: Long = 0L,
)