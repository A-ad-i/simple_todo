package com.vik.todolistdemo.presentation.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.vik.todolistdemo.domain.model.ToDo
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

// Material date pickers represent a calendar date as midnight UTC.
private const val MILLIS_PER_DAY = 86_400_000L

internal fun LocalDate.displayDate(): String =
    format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))

internal fun priorityLabel(priority: Float) = when (priority.toInt()) {
    1 -> "Low"
    2 -> "Medium"
    3 -> "High"
    else -> "None"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun TaskEditor(
    original: ToDo?,
    categories: List<String>,
    onDismiss: () -> Unit,
    onSave: (String, String, Float, LocalDate?) -> Unit,
) {
    var title by rememberSaveable { mutableStateOf(original?.title.orEmpty()) }
    var category by rememberSaveable { mutableStateOf(original?.category ?: "Personal") }
    var priority by rememberSaveable { mutableFloatStateOf(original?.priority ?: 0f) }
    var dueDay by rememberSaveable { mutableStateOf(original?.dueDate?.toEpochDay()) }
    var pickingDate by rememberSaveable { mutableStateOf(false) }
    var pickingCategory by remember { mutableStateOf(false) }
    val dueDate = dueDay?.let { LocalDate.ofEpochDay(it) }
    val priorityName = priorityLabel(priority)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(if (original == null) "New task" else "Edit task", style = MaterialTheme.typography.titleLarge)
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )
            Column {
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category") },
                    placeholder = { Text("Personal") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    trailingIcon = {
                        IconButton(onClick = { pickingCategory = true }) {
                            Icon(Icons.Default.ArrowDropDown, "Choose category")
                        }
                    },
                )
                DropdownMenu(expanded = pickingCategory, onDismissRequest = { pickingCategory = false }) {
                    categories.forEach { name ->
                        DropdownMenuItem(
                            text = { Text(name) },
                            onClick = {
                                category = name
                                pickingCategory = false
                            },
                        )
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(onClick = { pickingDate = true }, modifier = Modifier.weight(1f)) {
                    Text(dueDate?.let { "Due ${it.displayDate()}" } ?: "Set due date")
                }
                if (dueDate != null) {
                    TextButton(onClick = { dueDay = null }) { Text("Clear date") }
                }
            }
            Text("Priority: $priorityName", style = MaterialTheme.typography.labelLarge)
            Slider(
                value = priority,
                onValueChange = { priority = it },
                valueRange = 0f..3f,
                steps = 2,
                modifier = Modifier.semantics {
                    contentDescription = "Priority"
                    stateDescription = priorityName
                },
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                TextButton(onClick = onDismiss) { Text("Cancel") }
                Button(
                    onClick = { onSave(title, category, priority, dueDate) },
                    enabled = title.isNotBlank(),
                    modifier = Modifier.weight(1f),
                ) {
                    Text(if (original == null) "Add task" else "Save changes")
                }
            }
        }
    }

    if (pickingDate) {
        val picker = rememberDatePickerState(initialSelectedDateMillis = dueDay?.times(MILLIS_PER_DAY))
        DatePickerDialog(
            onDismissRequest = { pickingDate = false },
            confirmButton = {
                TextButton(
                    enabled = picker.selectedDateMillis != null,
                    onClick = {
                        dueDay = picker.selectedDateMillis?.div(MILLIS_PER_DAY)
                        pickingDate = false
                    },
                ) { Text("Set date") }
            },
            dismissButton = {
                TextButton(onClick = { pickingDate = false }) { Text("Cancel") }
            },
        ) {
            DatePicker(state = picker)
        }
    }
}
