package com.vik.todolistdemo.presentation.compose

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.vik.todolistdemo.domain.model.ToDo

@Composable
fun ToDoListRow(item: ToDo, onDelete: () -> Unit, onEdit: () -> Unit, onToggle: () -> Unit) {
    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(
                checked = item.isDone,
                onCheckedChange = { onToggle() },
                modifier = Modifier.semantics { contentDescription = "Complete ${item.title}" },
            )
            Column(Modifier.weight(1f).padding(vertical = 6.dp)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (item.isDone) TextDecoration.LineThrough else null,
                )
                Text(
                    text = item.category,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = item.dueDate?.let { "Due ${it.displayDate()}" } ?: "No due date",
                    style = MaterialTheme.typography.bodySmall,
                )
                if (item.priority > 0f) {
                    Text(
                        text = "${priorityLabel(item.priority)} priority",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (item.priority == 3f && !item.isDone) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                    )
                }
            }
            IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, "Edit ${item.title}") }
            IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, "Delete ${item.title}") }
        }
    }
}
