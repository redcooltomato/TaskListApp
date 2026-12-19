package com.example.myapplication123

import android.graphics.drawable.shapes.Shape
import android.os.Bundle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication123.ui.theme.MyApplication123Theme

data class Task(val description: String, var done: Boolean)

class TaskViewModel(): ViewModel() {
    val tasks = mutableStateListOf<Task>()

    fun addTask(task: Task) {
        tasks.add(task)
    }

    fun changeTask(newTask: Task, idx: Int) {
        tasks[idx] = newTask
    }

    fun removeTask(task: Task) {
        tasks.remove(task)
    }
}

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication123Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(title = {
                            Text("Список дел")
                        })
                    }
                ){ innerPadding ->
                    val viewModel: TaskViewModel = viewModel()

                    Column(modifier =
                        Modifier
                            .padding((innerPadding))
                            .padding(horizontal = 8.dp)) {
                        AddTask(viewModel)

                        TaskList(
                            viewModel,
                            Modifier
                                .fillMaxSize()
                                .weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AddTask(viewModel: TaskViewModel) {
    var typing by rememberSaveable {
        mutableStateOf("")
    }

    Row() {
        TextField(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.70f)
                .padding(horizontal = 5.dp)
                .padding(top = 6.dp),
            value = typing,
            onValueChange = { newText: String ->
                typing = newText
            },
            singleLine = true
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.30f)
                .padding(horizontal = 5.dp, vertical = 5.dp),
            onClick = {
                if (typing.trim().isNotEmpty()) {
                    viewModel.addTask(
                        Task(typing, false)
                    )
                }
            },
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                "Добавить",
                fontSize = 12.sp,
            )
        }
    }
}

@Composable
fun TaskList(viewModel: TaskViewModel, modifier: Modifier) {
    LazyColumn(
        modifier = modifier
    ) {
        itemsIndexed(viewModel.tasks) { idx, task ->
            TaskCard(task, idx, viewModel)
        }
    }
}

@Composable
fun TaskCard(task: Task, idx: Int, viewModel: TaskViewModel) {
    Card(
        Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        Row() {
            Text(
                task.description,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.8f)
                    .padding(10.dp),
                textAlign = TextAlign.Left,
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.2f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Checkbox(
                    modifier = Modifier
                        .fillMaxSize(),
                    checked = task.done,
                    onCheckedChange = { newDone ->
                        viewModel.changeTask(task.copy(done = newDone), idx)
                    }
                )


                Text(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 10.dp)
                        .clickable(onClick = {
                            viewModel.removeTask(task)
                        }),
                    text = "X",
                    color = Color.Red,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddTaskPreview() {
    val viewModel: TaskViewModel = viewModel()

    viewModel.addTask(Task("сделать 1", false))
    viewModel.addTask(Task("сделать 2", false))
    viewModel.addTask(Task("сделать 3", false))

    AddTask(
        viewModel
    )
}

@Preview(showBackground = true)
@Composable
fun TaskListPreview() {
    val viewModel: TaskViewModel = viewModel()

    viewModel.addTask(Task("сделать 1", false))
    viewModel.addTask(Task("сделать 2", false))
    viewModel.addTask(Task("сделать 3", false))

    TaskList(viewModel,
        Modifier
            .fillMaxSize()
    )
}