package com.vik.todolistdemo

import com.vik.todolistdemo.data.mapper.toDo
import com.vik.todolistdemo.data.mapper.toEntity
import com.vik.todolistdemo.domain.model.ToDo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate

class TaskMappingTest {
    @Test
    fun defaultsSurviveRoundTrip() {
        val task = ToDo(id = "1", title = "Read")
        val stored = task.toEntity()
        assertEquals("Personal", stored.category)
        assertEquals(0f, stored.priority, 0f)
        assertNull(stored.dueDateEpochDay)
        assertEquals(task, stored.toDo())
    }

    @Test
    fun completionAndDateRemovalPreserveCustomFields() {
        val task = ToDo(
            id = "2",
            title = "Submit project",
            category = "College",
            priority = 3f,
            dueDate = LocalDate.of(2028, 2, 29),
        )
        val completed = task.toEntity().toDo().copy(isDone = true)
        assertEquals(task.copy(isDone = true), completed.toEntity().toDo())
        val cleared = completed.copy(dueDate = null)
        assertEquals(cleared, cleared.toEntity().toDo())
    }
}
