package com.example.todo_list.User_interface.screens.Home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    homeViewModel: HomeViewModel = viewModel()
) {
    val todo = homeViewModel.todo.collectAsState()
    var todoDescription by remember { mutableStateOf(TextFieldValue("")) }
    var todoTitle by remember { mutableStateOf(TextFieldValue("")) }
    var todoId by remember { mutableStateOf(TextFieldValue("")) }
    var todoDuedate by remember { mutableStateOf("") }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = todoDescription,
            onValueChange = { todoDescription = it },
            label = { Text(text = "Todo description") },
            maxLines = 1
        )
        OutlinedTextField(
            value = todoTitle,
            onValueChange = { todoTitle = it },
            label = { Text(text = "Todo title") },
            minLines = 1
        )
        TextField(
            value = todoDuedate,
            onValueChange = { todoDuedate = it },
            label = { Text(text = "Date of occurrence") }
        )

        TextField(
            value = todoId,
            onValueChange = { todoId = it },
            label = { Text(text = "Todo Id") }
        )

        OutlinedButton(
            onClick = {
                homeViewModel.createtodo(
                    description = todoDescription.text,
                    title = todoTitle.text,
                    createdAt = null,
                    dueDate = todoDuedate.toLongOrNull() ?: 0L,
                    id = todoId.text.toIntOrNull()
                )
            }
        ) {
            Text(text = "Create Todo")
        }
        HorizontalDivider()
        Text(
            text = todo.value.description
        )
        Text(
            text = todo.value.title
        )
    }
}
