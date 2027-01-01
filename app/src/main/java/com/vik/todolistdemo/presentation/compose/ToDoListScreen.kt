package com.vik.todolistdemo.presentation.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vik.todolistdemo.presentation.viewmodel.ToDoListViewModel

@Composable
fun ToDoListScreen(modifier: Modifier = Modifier, viewModel: ToDoListViewModel) {
    val state by viewModel.uiState.collectAsState()
    var showEditor by rememberSaveable { mutableStateOf(false) }
    var editingId by rememberSaveable { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(onClick = {
                editingId = null
                showEditor = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add task")
            }
        },
    ) { padding ->
        if (state.items.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No tasks yet. Tap + to add one.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(bottom = 88.dp),
            ) {
                items(state.items, key = { it.id }) { item ->
                    ToDoListRow(
                        item = item,
                        onDelete = { viewModel.deleteToDo(item) },
                        onEdit = {
                            editingId = item.id
                            showEditor = true
                        },
                        onToggle = { viewModel.toggleToDo(item) },
                    )
                }
            }
        }
    }

    if (showEditor) {
        val original = state.items.find { it.id == editingId }
        if (editingId == null || original != null) {
            TaskEditor(
                original = original,
                categories = (listOf("Personal", "Work", "Study", "Shopping") +
                    state.items.map { it.category }).distinct(),
                onDismiss = { showEditor = false },
                onSave = { title, category, priority, date ->
                    viewModel.saveTask(original, title, category, priority, date)
                    showEditor = false
                },
            )
        }
    }
}
