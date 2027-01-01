package com.vik.todolistdemo.domain.model

import java.time.LocalDate

data class ToDo(
    val id: String,
    val title: String,
    val isDone: Boolean = false,
    val category: String = "Personal",
    val priority: Float = 0f,
    val dueDate: LocalDate? = null
)
