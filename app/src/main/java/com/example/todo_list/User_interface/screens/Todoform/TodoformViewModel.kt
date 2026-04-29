package com.example.todo_list.User_interface.screens.Todoform

import androidx.lifecycle.ViewModel
import com.example.todo_list.data.model.TodoModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoformViewModel: ViewModel() {
    private val _todoform = MutableStateFlow<TodoModel>(TodoModel())
    val todoform = _todoform.asStateFlow()

    fun createtodoform(
        id: Int? = null,
        createdAt: Long? = null,
        title: String = "",
        description: String = "",
        media: String = "",
        isComplete: Boolean = false,
        dueDate: Long = 0L
    ){
        _todoform.value = TodoModel(
            id = id,
            title = title,
            createdAt = createdAt,
            media = media,
            description = description,
            isComplete = isComplete,
            dueDate = dueDate
        )
    }
}