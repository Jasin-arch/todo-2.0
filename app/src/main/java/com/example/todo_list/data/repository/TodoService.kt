package com.example.todo_list.data.repository

import com.example.todo_list.data.model.TodoModel


interface TodoService {
    suspend fun createTask(todo: TodoModel):TodoModel? // create task
    suspend fun getAllTasks(): List<TodoModel> // read all tasks
    suspend fun getTask(id:Int): TodoModel? // read one task
    suspend fun updateTask(todo: TodoModel): TodoModel? // update task
    suspend fun deleteTask(id:Int): Boolean // delete task and return true or false based on success
}
