package com.vik.todolistdemo.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class ToDoEntity(
    @PrimaryKey val id: String,
    val title: String,
    val isDone: Boolean,
    @ColumnInfo(defaultValue = "'Personal'") val category: String,
    @ColumnInfo(defaultValue = "0") val priority: Float,
    val dueDateEpochDay: Long?,
)
