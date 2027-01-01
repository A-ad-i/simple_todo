package com.vik.todolistdemo.data.mapper

import com.vik.todolistdemo.data.local.ToDoEntity
import com.vik.todolistdemo.domain.model.ToDo
import java.time.LocalDate

fun ToDoEntity.toDo() = ToDo(
    id = id,
    title = title,
    isDone = isDone,
    category = category,
    priority = priority,
    dueDate = dueDateEpochDay?.let { LocalDate.ofEpochDay(it) },
)

fun ToDo.toEntity() = ToDoEntity(
    id = id,
    title = title,
    isDone = isDone,
    category = category,
    priority = priority,
    dueDateEpochDay = dueDate?.toEpochDay(),
)
