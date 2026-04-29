package com.example.todo_list.data.repository

import com.example.todo_list.data.model.TodoModel
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.Storage


class TodoRepository : TodoService {

    val supabase = createSupabaseClient(
        supabaseUrl = "https://pweitsumlvptipuizwpe.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InB3ZWl0c3VtbHZwdGlwdWl6d3BlIiwicm9sZSI6ImFub24iLCJpYXQiOjE3Nzc0MTMzMjEsImV4cCI6MjA5Mjk4OTMyMX0.OpU9Ypqe3gx5eVIWrPtpQteVw5Nr1j7g8q1L7DiOVOA"
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
    }

    override suspend fun createTask(todo: TodoModel): TodoModel? {
        val task = supabase.from("todo").insert(todo) {
            select()
        }.decodeSingle<TodoModel>()
        return task
    }

    override suspend fun getAllTasks(): List<TodoModel> {
        val tasks = supabase.from("todo").select().decodeList<TodoModel>()
        return tasks
    }
    override suspend fun getTask(id: Int): TodoModel? {
        val todo = supabase.from("todo").select() {
            filter {
                eq("id", id)
            }
        }.decodeAsOrNull<TodoModel>()
        return todo
    }

    override suspend fun updateTask(todo: TodoModel): TodoModel? {
        val todo = supabase.from("todo").update(
            todo
        ) {
            select()
            filter {
                eq("id", todo.id!!)
            }
        }.decodeSingle<TodoModel>()
        return todo
    }

    override suspend fun deleteTask(id: Int): Boolean {
        supabase.from("todo").delete {
            filter {
                eq("id", id)
            }
        }
        return getTask(id) == null
    }
}
