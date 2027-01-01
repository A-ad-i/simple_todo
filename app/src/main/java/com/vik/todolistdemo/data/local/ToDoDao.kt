package com.vik.todolistdemo.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ToDoDao {

    @Query("Select * from todos")
    fun getToDos(): Flow<List<ToDoEntity>>

    @Insert
    suspend fun insert(toDoEntity: ToDoEntity)

    @Delete
    suspend fun delete(toDoEntity: ToDoEntity)

    @Update
    suspend fun update(toDoEntity: ToDoEntity)

}