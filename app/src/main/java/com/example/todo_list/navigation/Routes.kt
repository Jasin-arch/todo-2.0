package com.example.todo_list.navigation

sealed class Routes(val route: String) {

    object Home : Routes("home")

    object Form : Routes("form")

    object Detail : Routes("detail/{taskId}") {
        fun createRoute(taskId: Int) = "detail/$taskId"
    }
}