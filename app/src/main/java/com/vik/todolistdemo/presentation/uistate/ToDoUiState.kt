package com.vik.todolistdemo.presentation.uistate

import com.vik.todolistdemo.domain.model.ToDo

data class ToDoUiState(
    val items: List<ToDo> = emptyList(),
)
