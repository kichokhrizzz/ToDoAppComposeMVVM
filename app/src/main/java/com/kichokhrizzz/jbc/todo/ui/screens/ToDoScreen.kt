package com.kichokhrizzz.jbc.todo.ui.screens

import ToDoViewModel
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kichokhrizzz.jbc.todo.ui.model.TaskModel

@Composable
fun ToDoScreen(modifier: Modifier = Modifier, vm: ToDoViewModel) {
    var showBottomSheet by remember { mutableStateOf(false) }

    // Observar las tareas desde el ViewModel
    val tasks by vm.tasks.observeAsState(emptyList())

    Box(
        modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        LazyColumn {
            items(tasks) { task ->
                TaskItem(task)
            }
        }
        AddTaskBtn(
            Modifier.align(Alignment.BottomEnd),
            { showBottomSheet = true }
        )
    }
    if (showBottomSheet) {
        CreateTaskBottomSheet(
            onDismiss = { showBottomSheet = false },
            onCreateTask = { name, description ->
                vm.addTask(TaskModel(taskName = name, taskDescription = description))
                showBottomSheet = false
            }
        )
    }
}

@Composable
fun TaskItem(item: TaskModel) {
    Card(
        Modifier
            .padding(bottom = 16.dp)
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.taskName, fontSize = 18.sp, fontWeight = FontWeight.W600)
            Text(text = item.taskDescription, fontSize = 14.sp)
        }
    }
}

@Composable
fun AddTaskBtn(modifier: Modifier, onClick: () -> Unit) {
    FloatingActionButton(onClick = { onClick() }, modifier) {
        Icon(Icons.Filled.Add, "Add Task")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateTaskBottomSheet(
    onDismiss: () -> Unit,
    onCreateTask: (String, String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState()

    var taskName by remember { mutableStateOf("") }
    var taskDescription by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Text("Crear nueva tarea", fontSize = 18.sp, fontWeight = FontWeight.Bold)

            OutlinedTextField(
                value = taskName,
                onValueChange = { taskName = it },
                label = { Text("Nombre de la Tarea") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )

            OutlinedTextField(
                value = taskDescription,
                onValueChange = { taskDescription = it },
                label = { Text("Descripción de la Tarea") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )

            Button(
                onClick = {
                    if (taskName.isNotBlank()) {
                        onCreateTask(taskName, taskDescription)
                        taskName = ""
                        taskDescription = ""
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text("Crear Tarea")
            }
        }
    }
}
