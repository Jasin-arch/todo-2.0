package com.example.todo_list.User_interface.screens.Todoform

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
@Composable
fun TodoFormScreen(
    modifier: Modifier = Modifier,
    todoformViewModel: TodoformViewModel = viewModel(),
){
    val todoform = todoformViewModel.todoform.collectAsState()
    var todoid by remember { mutableStateOf(TextFieldValue()) }
    var todotitle by remember { mutableStateOf(TextFieldValue("")) }


    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
    ){
     OutlinedTextField(
         value = todoid,
         onValueChange = { todoid = it },
         label = {
             Text(
                 text = "Enter todo Id"
             )
         },
         maxLines = 1

     )
    OutlinedTextField(
        value = todotitle,
        onValueChange = { todotitle = it },
        label = {
            Text(
                text = "Enter todo title"
            )
        },
        maxLines = 1
        )


        OutlinedButton(
            onClick = {
                todoformViewModel.createtodoform(
                    id = todoid.text.toIntOrNull(),
                    title = todotitle.text
                )
            }
        ) {
            Text(text = "Create todo")
        }
        HorizontalDivider()

        Text(
            text = todoform.value.title
        )
        Text(
            text = todoform.value.title
        )
    }
}
