package com.vik.todolistdemo

import android.content.Context
import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import com.vik.todolistdemo.data.local.ToDoDatabase
import com.vik.todolistdemo.data.mapper.toDo
import com.vik.todolistdemo.data.mapper.toEntity
import com.vik.todolistdemo.domain.model.ToDo
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.util.UUID

class TaskMigrationTest {
    @Test
    fun upgradePreservesTasksAndSavesNewFields() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "migration-${UUID.randomUUID()}.db"
        fun openDatabase() = Room.databaseBuilder(context, ToDoDatabase::class.java, name)
            .addMigrations(ToDoDatabase.MIGRATION_1_2)
            .build()

        try {
            context.openOrCreateDatabase(name, Context.MODE_PRIVATE, null).use { db ->
                db.execSQL(
                    "CREATE TABLE todos (id TEXT NOT NULL PRIMARY KEY, " +
                        "title TEXT NOT NULL, isDone INTEGER NOT NULL)",
                )
                db.execSQL("INSERT INTO todos VALUES ('1', 'Read', 1)")
                db.version = 1
            }
            val original = ToDo("1", "Read", isDone = true)
            val edited = original.copy(
                category = "Books",
                priority = 2f,
                dueDate = LocalDate.of(2028, 2, 29),
            )
            runBlocking {
                val db = openDatabase()
                try {
                    val dao = db.getDao()
                    assertEquals(original, dao.getToDos().first().single().toDo())
                    dao.update(edited.toEntity())
                } finally {
                    db.close()
                }
                val reopened = openDatabase()
                try {
                    assertEquals(edited, reopened.getDao().getToDos().first().single().toDo())
                } finally {
                    reopened.close()
                }
            }
        } finally {
            context.deleteDatabase(name)
        }
    }
}
