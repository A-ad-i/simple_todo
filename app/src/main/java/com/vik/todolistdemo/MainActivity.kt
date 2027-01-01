package com.vik.todolistdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Room
import com.vik.todolistdemo.data.local.ToDoDatabase
import com.vik.todolistdemo.data.repository.ToDoRepositoryImpl
import com.vik.todolistdemo.domain.usecase.AddToDoUseCase
import com.vik.todolistdemo.domain.usecase.DeleteToDoUseCase
import com.vik.todolistdemo.domain.usecase.GetToDosUseCase
import com.vik.todolistdemo.domain.usecase.UpdateToDoUseCase
import com.vik.todolistdemo.presentation.compose.ToDoListScreen
import com.vik.todolistdemo.presentation.viewmodel.ToDoListViewModel
import com.vik.todolistdemo.ui.theme.ToDoListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = Room.databaseBuilder(applicationContext, ToDoDatabase::class.java, "todo_db")
            .addMigrations(ToDoDatabase.MIGRATION_1_2)
            .build()
        val dao = database.getDao()
        val repository = ToDoRepositoryImpl(dao)
        val viewModel = ToDoListViewModel(
            addToDoUseCase = AddToDoUseCase(repository),
            deleteToDoUseCase = DeleteToDoUseCase(repository),
            updateToDoUseCase = UpdateToDoUseCase(repository),
            getToDoUseCase = GetToDosUseCase(repository),
        )
        setContent {
            ToDoListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ToDoListScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ToDoListTheme {
        Greeting("Android")
    }
}