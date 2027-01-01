package com.vik.todolistdemo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vik.todolistdemo.domain.model.ToDo
import com.vik.todolistdemo.domain.usecase.AddToDoUseCase
import com.vik.todolistdemo.domain.usecase.DeleteToDoUseCase
import com.vik.todolistdemo.domain.usecase.GetToDosUseCase
import com.vik.todolistdemo.domain.usecase.UpdateToDoUseCase
import com.vik.todolistdemo.presentation.uistate.ToDoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID

class ToDoListViewModel(
    private val addToDoUseCase: AddToDoUseCase,
    private val deleteToDoUseCase: DeleteToDoUseCase,
    private val updateToDoUseCase: UpdateToDoUseCase,
    private val getToDoUseCase: GetToDosUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(ToDoUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getToDoUseCase().collect { items ->
                _uiState.value = ToDoUiState(items = items)
            }
        }
    }

    fun saveTask(original: ToDo?, title: String, category: String, priority: Float, dueDate: LocalDate?) {
        if (title.isBlank()) return
        val task = ToDo(
            id = original?.id ?: UUID.randomUUID().toString(),
            title = title.trim(),
            isDone = original?.isDone ?: false,
            category = category.trim().ifBlank { "Personal" },
            priority = priority,
            dueDate = dueDate,
        )
        viewModelScope.launch {
            if (original == null) addToDoUseCase(task) else updateToDoUseCase(task)
        }
    }

    fun deleteToDo(item: ToDo) {
        viewModelScope.launch { deleteToDoUseCase(item) }
    }

    fun toggleToDo(item: ToDo) {
        viewModelScope.launch { updateToDoUseCase(item.copy(isDone = !item.isDone)) }
    }
}
