package com.example.todo_list.User_interface.screens.Home

import androidx.lifecycle.ViewModel
import com.example.todo_list.data.model.TodoModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel: ViewModel() {

    //    state (backing property +actual state
    private val _todo = MutableStateFlow<TodoModel>(TodoModel())
    val todo = _todo.asStateFlow()

    //    "CRUD" - methods
    fun createtodo(
        id: Int? = null,
        title: String = "",
        createdAt: Long? = null,
        description: String = "",
        media: String = "",
        isComplete: Boolean = false,
        dueDate: Long = 0L
    ) {
        _todo.value = TodoModel(
            id = id,
            title = title,
            createdAt = createdAt,
            description = description,
            media = media,
            isComplete = isComplete,
            dueDate = dueDate
        )
    }

}