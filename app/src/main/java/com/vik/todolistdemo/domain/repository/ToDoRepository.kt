package com.vik.todolistdemo.domain.repository

import com.vik.todolistdemo.domain.model.ToDo
import kotlinx.coroutines.flow.Flow

interface ToDoRepository {
    fun getToDos(): Flow<List<ToDo>>
    suspend fun addToDo(toDo: ToDo)
    suspend fun deleteToDo(toDo: ToDo)
    suspend fun updateToDo(toDo: ToDo)
}