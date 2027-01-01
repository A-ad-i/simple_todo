package com.vik.todolistdemo.domain.usecase

import com.vik.todolistdemo.domain.model.ToDo
import com.vik.todolistdemo.domain.repository.ToDoRepository

class AddToDoUseCase(private val repository: ToDoRepository) {
    suspend operator fun invoke(toDo: ToDo) = repository.addToDo(toDo)
}

class DeleteToDoUseCase(private val repository: ToDoRepository) {
    suspend operator fun invoke(toDo: ToDo) = repository.deleteToDo(toDo)
}

class UpdateToDoUseCase(private val repository: ToDoRepository) {
    suspend operator fun invoke(toDo: ToDo) = repository.updateToDo(toDo)
}

class GetToDosUseCase(private val repository: ToDoRepository) {
    operator fun invoke() = repository.getToDos()
}