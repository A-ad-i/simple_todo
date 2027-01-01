package com.vik.todolistdemo.data.repository

import com.vik.todolistdemo.data.local.ToDoDao
import com.vik.todolistdemo.data.mapper.toDo
import com.vik.todolistdemo.data.mapper.toEntity
import com.vik.todolistdemo.domain.model.ToDo
import com.vik.todolistdemo.domain.repository.ToDoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

class ToDoRepositoryImpl(private val dao: ToDoDao) : ToDoRepository {

    override fun getToDos(): Flow<List<ToDo>> =
        dao.getToDos().map { list -> list.map { it.toDo() } }

    override suspend fun addToDo(toDo: ToDo) {
        dao.insert(toDo.toEntity())
    }

    override suspend fun deleteToDo(toDo: ToDo) {
        dao.delete(toDo.toEntity())
    }

    override suspend fun updateToDo(toDo: ToDo) {
        dao.update(toDo.toEntity())
    }
}