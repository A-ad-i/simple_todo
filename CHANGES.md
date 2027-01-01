# How to save a category, priority and due date

**To create a category, tap the word Personal, erase it and type your own name.** The little arrow opens the list of existing names. Move the slider to set priority. **Tap Add task or Save changes once to save everything together.** There is no separate button for saving a category or priority.

I changed the app so you can enter these details, see them on the task card and reopen a saved task to edit them. Previously the edit form only let you change the title, the **+** button had no form to open, and the database had nowhere to store the extra details.

## Try it on your phone

Make one example task called **Submit project**. You can do this entirely in the app.

1. Tap **+**. A panel called **New task** opens from the bottom.
2. Tap **Title** and type `Submit project`. The save button stays disabled if the title is empty or only spaces.
3. Tap **inside the Category box**, on **Personal**. Delete that text and type `College`. You can leave it there without opening the arrow menu.
4. Tap **Set due date**, choose a day and tap **Set date**. This puts the day in the form. You can skip this step.
5. Drag the slider under **Priority** until the label reads **Priority: High**.
6. Tap **Add task** at the bottom. If the keyboard covers it, hide the keyboard or scroll the panel up.
7. Look for the new card. Now tap **+** again and tap the **down arrow** in Category. **College** should be in the list. Tap **Cancel** to leave without creating a second task.

Here is the difference between the two places you can tap in the Category box.

```text
New task
Title       [ Submit project                ]
Category    [ Personal                    ▼ ]
              ^                           ^
              Tap here to type            Tap here to choose

            [ Set due date ]
Priority: High
              ○────────○────────○────────●
            [ Cancel ]          [ Add task ]
```

**To change a saved task**, tap the **pencil** on its card. The form opens with the saved details. Change any field and tap **Save changes**. Tapping **Cancel** on the form or dismissing it discards the draft. Tapping the checkbox on the card changes completion immediately. The trash icon deletes the task.

If you picked **29 February 2028**, the card should look roughly like this. Your phone’s language settings determine the date format.

```text
☐  Submit project          [pencil] [trash]
   College
   Due Feb 29, 2028
   High priority
```

## Find an answer

- [How do I reuse, rename or remove a category?](#how-categories-work)
- [How do I add a permanent choice in Kotlin?](#adding-a-permanent-choice-in-kotlin)
- [What do the slider and date buttons actually save?](#priority-and-dates)
- [Which lines run when I type and press Save?](#follow-one-save-in-kotlin)
- [Where is the task stored and how does it get back on screen?](#inside-the-database)
- [Which files changed and why?](#before-and-after-by-file)
- [How can I check that it worked?](#checking-your-work)
- [Where can I see every added and removed line?](#line-by-line-comparisons)

## How categories work

**A task holds one category name. The dropdown is a list of suggestions.** For example, two tasks can each contain the text `College`. The menu shows that name once. Changing one task leaves the other alone.

| What you want | What to do | What happens |
| --- | --- | --- |
| Use a built-in category | Tap the arrow and pick Personal, Work, Study or Shopping. Save the task. | The chosen name appears on the card. These four names always appear in the menu. |
| Add a custom category | Replace the text in the box, then save a task with a title. | The saved name becomes a suggestion the next time you open the form. |
| Reuse a custom category | Open another task, tap the arrow, pick the name and save. | Both tasks now contain that name. |
| Rename a category | Edit the category text on each task that uses the old name. Save each edit. | There is no global rename button. The old suggestion disappears once no task uses it. |
| Remove a custom suggestion | Change the category on the last task using it. | You can keep the task. Deleting that last task would also remove the suggestion. |
| Leave the field blank | Clear the box and save. | The app uses Personal. A task always gets a category. |
| Use two categories on one task | The current design allows one. | Typing `Study, Work` makes one name containing a comma. |

**Why did my category disappear?** The app saves category names inside tasks. It rebuilds the menu from saved tasks each time you open it. Typing a name and pressing Cancel creates nothing. Completing the last task still keeps the name because completed tasks remain in the list. Changing the category on the last task or deleting that task removes the suggestion.

**Why do I see two similar names?** Spaces at the start and end are removed when saving. Capitalization is preserved, so `College` and `college` are different. Edit the spelling to match if you want one entry.

### Where the suggestions come from

The list comes from [ToDoListScreen.kt, lines 72–73](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L72-L73).

```kotlin
categories = (listOf("Personal", "Work", "Study", "Shopping") +
    state.items.map { it.category }).distinct(),
```

- `listOf(...)` supplies the four built-in names.
- `state.items` is the list of tasks. `map { it.category }` takes each task and keeps just its category name. Here `it` means the current task.
- `+` joins the built-in names and the names taken from tasks.
- `distinct()` keeps the first copy of each exact name. Two College tasks give you one College option.

### Adding a permanent choice in Kotlin

**Only do this if you want a name available even with zero tasks.** For an ordinary custom category, typing it in the app is enough.

For example, to make **Fitness** a built-in option, open [ToDoListScreen.kt, lines 72–73](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L72-L73). Replace only the two lines beginning with `categories =` and ending with `.distinct(),` with this example.

```kotlin
categories = (listOf("Personal", "Work", "Study", "Shopping", "Fitness") +
    state.items.map { it.category }).distinct(),
```

Run the app again and open the arrow menu. Fitness will be available on a fresh list. This change only adds a suggestion. It leaves the starting value Personal and existing saved tasks alone. No database upgrade is needed for an extra suggestion. **This guide uses Fitness as an example. The app still has its original four presets.**

If you want people to create categories in the app that survive removal of their last task, the app would need to store those names independently. The current version has no separate category table or category manager.

## Priority and dates

**How do I set or remove priority?** Open the task, slide until the text above the slider matches the level you want, then save the task. To remove the priority label, slide back to **None** and save.

| Slider position in the English layout | What the form shows | Number saved | What the card shows |
| --- | --- | --- | --- |
| Far left | None | 0 | No priority label |
| Second stop | Low | 1 | Low priority |
| Third stop | Medium | 2 | Medium priority |
| Far right | High | 3 | High priority, highlighted while unfinished |

The number stays the same when you check off the task. Completing a High task removes its special highlight and crosses out the title. Unchecking restores the highlight. Priority does not sort the list or create alerts.

**How do I save a date?** There are two confirmations. **Set date** accepts the day in the calendar. **Add task** or **Save changes** saves the task with that date. Calendar **Cancel** keeps the previous draft date. Form **Cancel** discards all edits.

**How do I change or clear it?** Tap the existing **Due …** button to pick another day. To remove it, tap **Clear date** and save the task. The card then says **No due date**. A due date stores a day only. There is no reminder time, alarm or notification.

## Follow one save in Kotlin

You can follow **Submit project** through the code without knowing Android terminology. Start with these three places where the values live.

| Place | What it holds | When it changes |
| --- | --- | --- |
| Form draft | What you are typing right now | Each keystroke, slider movement or calendar confirmation |
| Task in Kotlin | One `ToDo` object containing the values to save | When the form passes its values to `saveTask` |
| Database on the device | A row in a table called `todos` | When Room completes the insert or update |

### 1. What opens when I tap + or the pencil?

The screen keeps track of which task you are editing. The **+** button sets `editingId` to `null`, meaning “no existing task”. The pencil sets it to that card's unique ID. Both open the same form. See [ToDoListScreen.kt, lines 34–40](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L34-L40), [ToDoListScreen.kt, lines 52–60](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L52-L60) and [ToDoListScreen.kt, lines 67–71](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L67-L71).

The form calls the existing task `original`. It starts with these values in [TaskEditor.kt, lines 68–71](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt#L68-L71).

```kotlin
var title by rememberSaveable { mutableStateOf(original?.title.orEmpty()) }
var category by rememberSaveable { mutableStateOf(original?.category ?: "Personal") }
var priority by rememberSaveable { mutableFloatStateOf(original?.priority ?: 0f) }
var dueDay by rememberSaveable { mutableStateOf(original?.dueDate?.toEpochDay()) }
```

Read `original?.category ?: "Personal"` as “use the existing task's category if available, otherwise use Personal”. The same idea gives a new task priority zero and no date. A new task does not inherit the last category you used.

`var` means the value can change. `rememberSaveable` helps Android keep the draft while the screen redraws or rotates. **The word Saveable here refers to the draft. The database write happens in step 6.**

### 2. What happens when I type College?

In [TaskEditor.kt, lines 94–104](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt#L94-L104), the category field has two important lines.

```kotlin
value = category,
onValueChange = { category = it },
```

- `value = category` tells the box what to display.
- `onValueChange` runs whenever the text changes. Here `it` means the full new text in the box. After the last letter, `category` holds `"College"`.

Selecting a menu entry does this instead in [TaskEditor.kt, lines 109–114](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt#L109-L114).

```kotlin
category = name
pickingCategory = false
```

The first line puts the chosen name into the same variable. The second closes the menu. Both ways produce one piece of text. This is why you can type a completely new category without an **Add category** button.

### 3. How does the priority slider produce a number?

The slider in [TaskEditor.kt, lines 127–137](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt#L127-L137) reads and changes the draft priority.

```kotlin
value = priority,
onValueChange = { priority = it },
valueRange = 0f..3f,
steps = 2,
```

`0f..3f` gives the two endpoints. `steps = 2` adds two stops **between** them, making four positions. The `f` tells Kotlin this number has the type `Float`. Dragging to High puts `3f` in `priority`. The function `priorityLabel` in [TaskEditor.kt, lines 53–58](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt#L53-L58) turns that number into the word High for the screen.

### 4. Which line sends everything when I tap Save?

The save button in [TaskEditor.kt, lines 139–146](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt#L139-L146) hands over all four form values in one call.

```kotlin
onClick = { onSave(title, category, priority, dueDate) },
enabled = title.isNotBlank(),
```

`onSave` is a function passed into the form by its parent screen. The form calls it with the title, category, priority and date, in that order. The screen supplies this code in [ToDoListScreen.kt, lines 75–78](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L75-L78).

```kotlin
onSave = { title, category, priority, date ->
    viewModel.saveTask(original, title, category, priority, date)
    showEditor = false
},
```

For our example, the values are `"Submit project"`, `"College"`, `3f` and the chosen day. The screen adds `original` so the receiving function knows whether this is a new task or an edit. `showEditor = false` closes the panel. The write runs separately, so seeing the panel close alone does not prove the data was saved.

### 5. How does the app decide between adding and editing?

The ViewModel is the part of the app that handles actions from the screen. In [ToDoListViewModel.kt, lines 34–47](app/src/main/java/com/vik/todolistdemo/presentation/viewmodel/ToDoListViewModel.kt#L34-L47), `saveTask` builds the task and chooses the operation.

```kotlin
if (title.isBlank()) return
val task = ToDo(
    id = original?.id ?: UUID.randomUUID().toString(),
    title = title.trim(),
    isDone = original?.isDone ?: false,
    category = category.trim().ifBlank { "Personal" },
    priority = priority,
    dueDate = dueDate,
)
viewModelScope.launch {
    if (original == null) addToDoUseCase(task) else updateToDoUseCase(task)
}
```

| Code | Meaning for the example |
| --- | --- |
| `if (title.isBlank()) return` | Stop before saving if the title has no visible characters. |
| `original?.id ?: UUID.randomUUID().toString()` | Keep the ID on edits. Generate a unique ID for a new task. Two tasks may share a title. |
| `title.trim()` | Remove spaces at the beginning and end. |
| `original?.isDone ?: false` | Keep the checkbox state on edits. Start new tasks unchecked. |
| `category.trim().ifBlank { "Personal" }` | Turn `" College "` into `"College"`. Use Personal if nothing is left. |
| `priority = priority` | The left side names the task field. The right side is the value from the slider, here `3f`. |
| `dueDate = dueDate` | Keep the chosen day or `null` if there is none. |
| `viewModelScope.launch` | Start the save operation so the screen can keep responding. |
| `original == null` | If true, add a row. Otherwise update the row with the existing ID. |

### 6. Which line actually writes to the database?

Room is the Android library this project uses to store tasks on the device. The existing functions in [AllUseCases.kt, lines 6–16](app/src/main/java/com/vik/todolistdemo/domain/usecase/AllUseCases.kt#L6-L16) forward the add or update request to the repository, the part that handles storage. These are the two calls in [ToDoRepositoryImpl.kt, lines 18–20](app/src/main/java/com/vik/todolistdemo/data/repository/ToDoRepositoryImpl.kt#L18-L20) and [ToDoRepositoryImpl.kt, lines 26–28](app/src/main/java/com/vik/todolistdemo/data/repository/ToDoRepositoryImpl.kt#L26-L28).

**New task**

```kotlin
dao.insert(toDo.toEntity())
```

**Existing task**

```kotlin
dao.update(toDo.toEntity())
```

`toEntity()` prepares the database row. `dao` stands for *data access object*. It contains the operations Room uses to read and write rows. See `@Insert` and `@Update` in [ToDoDao.kt, lines 16–23](app/src/main/java/com/vik/todolistdemo/data/local/ToDoDao.kt#L16-L23). Room generates the database commands behind those annotations. **The same insert or update writes the category, priority and date together with the title, ID and completion state.**

## Inside the database

### Where exactly are my values?

[MainActivity.kt, lines 29–31](app/src/main/java/com/vik/todolistdemo/MainActivity.kt#L29-L31) opens a database named `todo_db`. [ToDoEntity.kt, lines 7–15](app/src/main/java/com/vik/todolistdemo/data/local/ToDoEntity.kt#L7-L15) defines a table named `todos`. A table works like a spreadsheet with one row per task. The ID is the unique value Room uses to find the right row when you edit.

| Column | Before the feature | Example after saving | After editing the same task |
| --- | --- | --- | --- |
| `id` | Stored | A generated ID | Same ID |
| `title` | Stored | Submit project | Submit project |
| `isDone` | Stored | Unchecked | Unchecked |
| `category` | Missing | College | Study |
| `priority` | Missing | 3 (High) | 1 (Low) |
| `dueDateEpochDay` | Missing | 21243 (29 Feb 2028) | Empty after Clear date |

**Why does the date look like a big number?** A calendar date has no time of day here. The date picker gives midnight in UTC as milliseconds. [TaskEditor.kt, lines 151–162](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt#L151-L162) divides by 86,400,000 milliseconds per day. The task uses a Kotlin `LocalDate`, and the database stores the day count starting at 1 January 1970. This keeps the chosen calendar day independent of time zone. The `?` in `LocalDate?` means a missing date is allowed.

### How does the card get those same values back?

The mapper translates between a task in the app and a database row. These are the three fields on the way **into storage** in [Mapper.kt, lines 16–23](app/src/main/java/com/vik/todolistdemo/data/mapper/Mapper.kt#L16-L23).

```kotlin
category = category,
priority = priority,
dueDateEpochDay = dueDate?.toEpochDay(),
```

Here are the same fields on the way **back to the app** in [Mapper.kt, lines 7–14](app/src/main/java/com/vik/todolistdemo/data/mapper/Mapper.kt#L7-L14).

```kotlin
category = category,
priority = priority,
dueDate = dueDateEpochDay?.let { LocalDate.ofEpochDay(it) },
```

The category and priority pass straight through. The date converts in both directions. If the date is missing, `?.` skips the conversion and leaves it empty.

1. Room returns the saved task list from [ToDoDao.kt, lines 13–14](app/src/main/java/com/vik/todolistdemo/data/local/ToDoDao.kt#L13-L14). A `Flow` means the app can receive a fresh list when the table changes.
2. [ToDoRepositoryImpl.kt, lines 15–16](app/src/main/java/com/vik/todolistdemo/data/repository/ToDoRepositoryImpl.kt#L15-L16) converts every row back into a task. [ToDoListViewModel.kt, lines 26–31](app/src/main/java/com/vik/todolistdemo/presentation/viewmodel/ToDoListViewModel.kt#L26-L31) puts that list in the screen's current state.
3. [ToDoListScreen.kt, line 28](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L28) reads that state. [ToDoListScreen.kt, lines 52–61](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt#L52-L61) draws a card for each task.
4. [ToDoListRow.kt, lines 38–62](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListRow.kt#L38-L62) reads `item.category`, `item.dueDate` and `item.priority`. It shows **No due date** for an empty date and skips the priority label when the number is zero.

The checkbox uses `item.copy(isDone = !item.isDone)` in [ToDoListViewModel.kt, lines 53–55](app/src/main/java/com/vik/todolistdemo/presentation/viewmodel/ToDoListViewModel.kt#L53-L55). It makes a copy with just the checkbox flipped, so the title, category, priority, date and ID carry over.

### Why did the database version change?

The Kotlin task in [ToDo.kt, lines 5–12](app/src/main/java/com/vik/todolistdemo/domain/model/ToDo.kt#L5-L12) already had the three fields. The old database row and both conversion functions only carried the ID, title and completion flag. That was the missing link. A task could have a category in memory and still lose it when reloaded.

A **migration** tells the app how to update an older database. [ToDoDatabase.kt, lines 8–18](app/src/main/java/com/vik/todolistdemo/data/local/ToDoDatabase.kt#L8-L18) moves version 1 to version 2. It adds three columns to the existing table. Old rows get Personal, priority 0 and no date. [MainActivity.kt, lines 29–31](app/src/main/java/com/vik/todolistdemo/MainActivity.kt#L29-L31) registers those instructions with Room. A fresh install starts with the new table.

**Keep your existing data in mind.** If the app has already opened a version 2 database, restoring version 1 source code alone can cause it to fail to open. Clearing app storage erases saved tasks.

## Before and after by file

This comparison starts immediately before the category, priority and due date update. **Nine files changed and three were added.** The table links to the implementation. The full comparison is at the end.

| File | Before | What changed and why |
| --- | --- | --- |
| [ToDoListScreen.kt](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListScreen.kt) | The + button set a flag that no form used. Edit only exposed the title. | Both actions now open one form. The task ID selects the right row. The screen builds category suggestions, tracks list items by ID and leaves room below the last card for the + button. |
| [TaskEditor.kt](app/src/main/java/com/vik/todolistdemo/presentation/compose/TaskEditor.kt) **New** | The edit controls lived inside the screen. | A scrollable panel now holds the draft, category menu, date picker, priority slider, Save and Cancel. Sharing it keeps Add and Edit consistent. |
| [ToDoListRow.kt](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListRow.kt) | Title, completion mark and action icons. | The card shows the category, due date and any set priority. It gives long titles room to wrap, adds a checkbox and strikethrough, and describes buttons for screen readers. |
| [ToDoUiState.kt](app/src/main/java/com/vik/todolistdemo/presentation/uistate/ToDoUiState.kt) | The screen kept a list, shared title input and unused loading flag. | It keeps the list. Each form owns its draft so cancelled text doesn't carry into the next task. |
| [ToDoListViewModel.kt](app/src/main/java/com/vik/todolistdemo/presentation/viewmodel/ToDoListViewModel.kt) | The add and update functions only took title changes from the form. | One save function handles all the fields. The ViewModel also handles flipping the checkbox. |
| [ToDoEntity.kt](app/src/main/java/com/vik/todolistdemo/data/local/ToDoEntity.kt) | Three columns. | Six columns give all the details a place in storage. |
| [Mapper.kt](app/src/main/java/com/vik/todolistdemo/data/mapper/Mapper.kt) | Copied three values. | Copies all six both ways and converts the date. |
| [ToDoDatabase.kt](app/src/main/java/com/vik/todolistdemo/data/local/ToDoDatabase.kt) | Database version 1. | Version 2 includes upgrade instructions for existing tasks. |
| [MainActivity.kt](app/src/main/java/com/vik/todolistdemo/MainActivity.kt) | Opened the database without the upgrade instructions. | Registers the upgrade and uses the app's context so the database doesn't depend on one screen. |
| [build.gradle.kts](app/build.gradle.kts) | The app supported Android 7, which lacks the built-in date APIs used here. The Room compiler was listed twice. | Enabled core library desugaring, which supplies date support on older devices. Kept the Room compiler in the build step called `kapt` and removed the extra copy from the app's runtime dependencies. |
| [TaskMappingTest.kt](app/src/test/java/com/vik/todolistdemo/TaskMappingTest.kt) **New** | No test of these conversions. | Checks defaults, a custom category, priority, a leap day, completion and removing a date. |
| [TaskMigrationTest.kt](app/src/androidTest/java/com/vik/todolistdemo/TaskMigrationTest.kt) **New** | No test of this database upgrade. | Creates a temporary old database, checks the upgrade, edits a task and reopens the test database to look for the saved details. |

**What stayed the same?** Your [ToDo.kt](app/src/main/java/com/vik/todolistdemo/domain/model/ToDo.kt) already defined the fields. The existing [AllUseCases.kt](app/src/main/java/com/vik/todolistdemo/domain/usecase/AllUseCases.kt), [ToDoRepository.kt](app/src/main/java/com/vik/todolistdemo/domain/repository/ToDoRepository.kt), [ToDoRepositoryImpl.kt](app/src/main/java/com/vik/todolistdemo/data/repository/ToDoRepositoryImpl.kt) and [ToDoDao.kt](app/src/main/java/com/vik/todolistdemo/data/local/ToDoDao.kt) already passed complete tasks or rows through. They are part of saving, even though their code didn't change.

**Which parts were choices?** The controls, storage, reading the fields back and showing them on the card were needed. The exact four presets, slider levels, checkbox design, priority highlight, form reorganization and build cleanup were choices I made. They can be changed independently of what a category means.

## Checking your work

Use a test task so you can try edits without changing anything important.

| Try this | Expected result |
| --- | --- |
| Save Submit project with College, High and a date. Wait for the card, close the app and reopen it. | The same card should show all three details. Tap the pencil to check the form too. |
| Pick Low and Study, then press Cancel. | The card should still say College and High. |
| Make the same changes again, clear the date and press Save changes. | One card should now show Study, Low priority and No due date. |
| Open the arrow menu on a new task. | If that was the last College task, College should be gone. Study remains because it is built in. |
| Tick and untick the example task. | The title style changes. Its saved details stay the same. |

### If something looks wrong

| Symptom | Check first |
| --- | --- |
| I only see four choices and no way to add one. | Close the dropdown. Tap the text to the left of the arrow. Remove Personal before typing. |
| The new name isn't in the menu while I'm typing. | The menu uses saved tasks. Save the task, wait for the card and reopen the form. |
| The button is grey. | Enter a title containing at least one visible character. |
| I selected a day but it disappeared. | Check that you pressed Set date in the calendar and then saved the task in the panel. |
| Priority disappeared from the card. | Edit the task. None is deliberately hidden on cards. Low, Medium and High should appear. |
| I have two cards with the same title. | The + button creates a new ID every time. Use the pencil to update the original. |
| I want to see what the database actually contains. | If you have the app database open in a database viewer, run the read-only query below against `todo_db`. Compare the row with the card. |

```sql
SELECT id, title, isDone, category, priority, dueDateEpochDay
FROM todos
WHERE title = 'Submit project'
```

If the row contains College and 3 but the card shows something else, check the read conversion in [Mapper.kt, lines 7–14](app/src/main/java/com/vik/todolistdemo/data/mapper/Mapper.kt#L7-L14) and card in [ToDoListRow.kt, lines 43–62](app/src/main/java/com/vik/todolistdemo/presentation/compose/ToDoListRow.kt#L43-L62). If the row itself has different values, follow the form, `saveTask` and write conversion in steps 2 through 6 above.

**What was actually tested?** The feature build succeeded. Three local tests passed, including the two new conversion tests and an existing sample test. The database upgrade test compiled, but Gradle found no connected device during that test run. A later successful app launch doesn't establish that the upgrade test ran. The phone checks above describe the expected behavior. I haven’t run them on a device.

## Line by line comparisons

The walkthrough above explains the behavior. For the exact changes, expand a filename below in a Markdown preview that supports expandable sections. In the text editor you can also search for the filename followed by ` · `. A leading **+** marks an added line. A leading **−** marks a removed line. Unmarked lines give the surrounding context. New files contain only additions. These comparisons use the editor contents before the feature and the accepted code, with line endings normalized.

<details>
<summary>ToDoListScreen.kt · modified · +38 / −95</summary>

```diff
 package com.vik.todolistdemo.presentation.compose

 import androidx.compose.foundation.layout.Box
+import androidx.compose.foundation.layout.PaddingValues
 import androidx.compose.foundation.layout.fillMaxSize
 import androidx.compose.foundation.layout.padding
 import androidx.compose.foundation.lazy.LazyColumn
 import androidx.compose.foundation.lazy.items
 import androidx.compose.material.icons.Icons
 import androidx.compose.material.icons.filled.Add
-import androidx.compose.material3.AlertDialog
-import androidx.compose.material3.ModalBottomSheet
-import androidx.compose.material3.rememberModalBottomSheetState
-import androidx.compose.material3.ExperimentalMaterial3Api
-import androidx.compose.material3.Button
-import androidx.compose.foundation.layout.Column
-import androidx.compose.foundation.layout.Arrangement
-import androidx.compose.foundation.layout.fillMaxWidth
-import androidx.compose.foundation.layout.padding
-import androidx.compose.ui.unit.dp
 import androidx.compose.material3.FloatingActionButton
 import androidx.compose.material3.Icon
-import androidx.compose.material3.MaterialTheme
-import androidx.compose.material3.OutlinedTextField
 import androidx.compose.material3.Scaffold
 import androidx.compose.material3.Text
-import androidx.compose.material3.TextButton
 import androidx.compose.runtime.Composable
 import androidx.compose.runtime.collectAsState
+import androidx.compose.runtime.getValue
 import androidx.compose.runtime.mutableStateOf
-import androidx.compose.runtime.remember
+import androidx.compose.runtime.saveable.rememberSaveable
+import androidx.compose.runtime.setValue
 import androidx.compose.ui.Alignment
 import androidx.compose.ui.Modifier
-import androidx.compose.ui.text.style.TextAlign
 import androidx.compose.ui.unit.dp
-import com.vik.todolistdemo.domain.model.ToDo
 import com.vik.todolistdemo.presentation.viewmodel.ToDoListViewModel

-@OptIn(ExperimentalMaterial3Api::class)
 @Composable
 fun ToDoListScreen(modifier: Modifier = Modifier, viewModel: ToDoListViewModel) {
-
-    val uiState = viewModel.uiState.collectAsState().value
-    val showAddDialog = remember { mutableStateOf(false) }
-    val showEditDialog = remember { mutableStateOf(false) }
-    val editItem = remember { mutableStateOf<ToDo?>(null) }
+    val state by viewModel.uiState.collectAsState()
+    var showEditor by rememberSaveable { mutableStateOf(false) }
+    var editingId by rememberSaveable { mutableStateOf<String?>(null) }

     Scaffold(
         modifier = modifier,
         floatingActionButton = {
             FloatingActionButton(onClick = {
-                showAddDialog.value = true
+                editingId = null
+                showEditor = true
             }) {
-                Icon(imageVector = Icons.Default.Add, contentDescription = "Add an item")
+                Icon(Icons.Default.Add, contentDescription = "Add task")
             }
-        }
-    ) { paddingValues ->
-
-        if (uiState.items.isEmpty()) {
-            Box(
-                Modifier
-                    .fillMaxSize()
-                    .padding(paddingValues)
-                    .padding(16.dp), contentAlignment = Alignment.Center
-            ) {
-                Text(
-                    "No tasks yet. Tap + to add one.",
-                    style = MaterialTheme.typography.bodyLarge,
-                    textAlign = TextAlign.Center
-                )
+        },
+    ) { padding ->
+        if (state.items.isEmpty()) {
+            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
+                Text("No tasks yet. Tap + to add one.")
             }
         } else {
-            LazyColumn(Modifier.padding(paddingValues)) {
-                items(uiState.items) { item ->
+            LazyColumn(
+                modifier = Modifier.fillMaxSize().padding(padding),
+                contentPadding = PaddingValues(bottom = 88.dp),
+            ) {
+                items(state.items, key = { it.id }) { item ->
                     ToDoListRow(
-                        item,
-                        onDelete = {
-                            viewModel.deleteToDo(item)
-                        },
+                        item = item,
+                        onDelete = { viewModel.deleteToDo(item) },
                         onEdit = {
-                            showEditDialog.value = true
-                            editItem.value = item
-                            viewModel.onTextChange(item.title)
+                            editingId = item.id
+                            showEditor = true
                         },
-                        onToggle = {
-                            viewModel.toggleToDo(item.copy(isDone = !item.isDone))
-                        })
+                        onToggle = { viewModel.toggleToDo(item) },
+                    )
                 }
             }
         }
     }

-    if (showEditDialog.value) {
-        ModalBottomSheet(
-            onDismissRequest = {
-                showEditDialog.value = false
-            },
-            sheetState = rememberModalBottomSheetState(
-                skipPartiallyExpanded = true
+    if (showEditor) {
+        val original = state.items.find { it.id == editingId }
+        if (editingId == null || original != null) {
+            TaskEditor(
+                original = original,
+                categories = (listOf("Personal", "Work", "Study", "Shopping") +
+                    state.items.map { it.category }).distinct(),
+                onDismiss = { showEditor = false },
+                onSave = { title, category, priority, date ->
+                    viewModel.saveTask(original, title, category, priority, date)
+                    showEditor = false
+                },
             )
-        ) {
-            Column(
-                modifier = Modifier
-                    .fillMaxWidth()
-                    .padding(20.dp),
-                verticalArrangement = Arrangement.spacedBy(16.dp)
-            ) {
-                Text("Update item")
-
-                OutlinedTextField(
-                    value = uiState.input,
-                    onValueChange = viewModel::onTextChange,
-                    label = { Text("Title") },
-                    modifier = Modifier.fillMaxWidth()
-                )
-
-                Button(
-                    onClick = {
-                        editItem.value?.let {
-                            viewModel.updateToDo(it)
-                        }
-                        showEditDialog.value = false
-                    },
-                    modifier = Modifier.fillMaxWidth()
-                ) {
-                    Text("Update")
-                }
-
-                TextButton(
-                    onClick = {
-                        showEditDialog.value = false
-                    },
-                    modifier = Modifier.fillMaxWidth()
-                ) {
-                    Text("Cancel")
-                }
-            }
         }
     }
 }
```

</details>

<details>
<summary>TaskEditor.kt · new · +171 / −0</summary>

```diff
+package com.vik.todolistdemo.presentation.compose
+
+import androidx.compose.foundation.layout.Arrangement
+import androidx.compose.foundation.layout.Column
+import androidx.compose.foundation.layout.Row
+import androidx.compose.foundation.layout.fillMaxWidth
+import androidx.compose.foundation.layout.padding
+import androidx.compose.foundation.rememberScrollState
+import androidx.compose.foundation.verticalScroll
+import androidx.compose.material.icons.Icons
+import androidx.compose.material.icons.filled.ArrowDropDown
+import androidx.compose.material3.Button
+import androidx.compose.material3.DatePicker
+import androidx.compose.material3.DatePickerDialog
+import androidx.compose.material3.DropdownMenu
+import androidx.compose.material3.DropdownMenuItem
+import androidx.compose.material3.ExperimentalMaterial3Api
+import androidx.compose.material3.Icon
+import androidx.compose.material3.IconButton
+import androidx.compose.material3.MaterialTheme
+import androidx.compose.material3.ModalBottomSheet
+import androidx.compose.material3.OutlinedButton
+import androidx.compose.material3.OutlinedTextField
+import androidx.compose.material3.Slider
+import androidx.compose.material3.Text
+import androidx.compose.material3.TextButton
+import androidx.compose.material3.rememberDatePickerState
+import androidx.compose.material3.rememberModalBottomSheetState
+import androidx.compose.runtime.Composable
+import androidx.compose.runtime.getValue
+import androidx.compose.runtime.mutableFloatStateOf
+import androidx.compose.runtime.mutableStateOf
+import androidx.compose.runtime.remember
+import androidx.compose.runtime.saveable.rememberSaveable
+import androidx.compose.runtime.setValue
+import androidx.compose.ui.Alignment
+import androidx.compose.ui.Modifier
+import androidx.compose.ui.semantics.contentDescription
+import androidx.compose.ui.semantics.semantics
+import androidx.compose.ui.semantics.stateDescription
+import androidx.compose.ui.unit.dp
+import com.vik.todolistdemo.domain.model.ToDo
+import java.time.LocalDate
+import java.time.format.DateTimeFormatter
+import java.time.format.FormatStyle
+
+// Material date pickers represent a calendar date as midnight UTC.
+private const val MILLIS_PER_DAY = 86_400_000L
+
+internal fun LocalDate.displayDate(): String =
+    format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))
+
+internal fun priorityLabel(priority: Float) = when (priority.toInt()) {
+    1 -> "Low"
+    2 -> "Medium"
+    3 -> "High"
+    else -> "None"
+}
+
+@OptIn(ExperimentalMaterial3Api::class)
+@Composable
+internal fun TaskEditor(
+    original: ToDo?,
+    categories: List<String>,
+    onDismiss: () -> Unit,
+    onSave: (String, String, Float, LocalDate?) -> Unit,
+) {
+    var title by rememberSaveable { mutableStateOf(original?.title.orEmpty()) }
+    var category by rememberSaveable { mutableStateOf(original?.category ?: "Personal") }
+    var priority by rememberSaveable { mutableFloatStateOf(original?.priority ?: 0f) }
+    var dueDay by rememberSaveable { mutableStateOf(original?.dueDate?.toEpochDay()) }
+    var pickingDate by rememberSaveable { mutableStateOf(false) }
+    var pickingCategory by remember { mutableStateOf(false) }
+    val dueDate = dueDay?.let { LocalDate.ofEpochDay(it) }
+    val priorityName = priorityLabel(priority)
+
+    ModalBottomSheet(
+        onDismissRequest = onDismiss,
+        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
+    ) {
+        Column(
+            modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(20.dp),
+            verticalArrangement = Arrangement.spacedBy(12.dp),
+        ) {
+            Text(if (original == null) "New task" else "Edit task", style = MaterialTheme.typography.titleLarge)
+            OutlinedTextField(
+                value = title,
+                onValueChange = { title = it },
+                label = { Text("Title") },
+                modifier = Modifier.fillMaxWidth(),
+                singleLine = true,
+            )
+            Column {
+                OutlinedTextField(
+                    value = category,
+                    onValueChange = { category = it },
+                    label = { Text("Category") },
+                    placeholder = { Text("Personal") },
+                    modifier = Modifier.fillMaxWidth(),
+                    singleLine = true,
+                    trailingIcon = {
+                        IconButton(onClick = { pickingCategory = true }) {
+                            Icon(Icons.Default.ArrowDropDown, "Choose category")
+                        }
+                    },
+                )
+                DropdownMenu(expanded = pickingCategory, onDismissRequest = { pickingCategory = false }) {
+                    categories.forEach { name ->
+                        DropdownMenuItem(
+                            text = { Text(name) },
+                            onClick = {
+                                category = name
+                                pickingCategory = false
+                            },
+                        )
+                    }
+                }
+            }
+            Row(verticalAlignment = Alignment.CenterVertically) {
+                OutlinedButton(onClick = { pickingDate = true }, modifier = Modifier.weight(1f)) {
+                    Text(dueDate?.let { "Due ${it.displayDate()}" } ?: "Set due date")
+                }
+                if (dueDate != null) {
+                    TextButton(onClick = { dueDay = null }) { Text("Clear date") }
+                }
+            }
+            Text("Priority: $priorityName", style = MaterialTheme.typography.labelLarge)
+            Slider(
+                value = priority,
+                onValueChange = { priority = it },
+                valueRange = 0f..3f,
+                steps = 2,
+                modifier = Modifier.semantics {
+                    contentDescription = "Priority"
+                    stateDescription = priorityName
+                },
+            )
+            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
+                TextButton(onClick = onDismiss) { Text("Cancel") }
+                Button(
+                    onClick = { onSave(title, category, priority, dueDate) },
+                    enabled = title.isNotBlank(),
+                    modifier = Modifier.weight(1f),
+                ) {
+                    Text(if (original == null) "Add task" else "Save changes")
+                }
+            }
+        }
+    }
+
+    if (pickingDate) {
+        val picker = rememberDatePickerState(initialSelectedDateMillis = dueDay?.times(MILLIS_PER_DAY))
+        DatePickerDialog(
+            onDismissRequest = { pickingDate = false },
+            confirmButton = {
+                TextButton(
+                    enabled = picker.selectedDateMillis != null,
+                    onClick = {
+                        dueDay = picker.selectedDateMillis?.div(MILLIS_PER_DAY)
+                        pickingDate = false
+                    },
+                ) { Text("Set date") }
+            },
+            dismissButton = {
+                TextButton(onClick = { pickingDate = false }) { Text("Cancel") }
+            },
+        ) {
+            DatePicker(state = picker)
+        }
+    }
+}
```

</details>

<details>
<summary>ToDoListRow.kt · modified · +38 / −34</summary>

```diff
 package com.vik.todolistdemo.presentation.compose

-import androidx.compose.foundation.layout.Arrangement
+import androidx.compose.foundation.layout.Column
 import androidx.compose.foundation.layout.Row
 import androidx.compose.foundation.layout.fillMaxWidth
 import androidx.compose.foundation.layout.padding
 import androidx.compose.material.icons.Icons
-import androidx.compose.material.icons.filled.Check
 import androidx.compose.material.icons.filled.Delete
 import androidx.compose.material.icons.filled.Edit
 import androidx.compose.material3.Card
+import androidx.compose.material3.Checkbox
 import androidx.compose.material3.Icon
 import androidx.compose.material3.IconButton
 import androidx.compose.material3.MaterialTheme
 import androidx.compose.material3.Text
 import androidx.compose.runtime.Composable
 import androidx.compose.ui.Alignment
 import androidx.compose.ui.Modifier
-import androidx.compose.ui.graphics.Color
+import androidx.compose.ui.semantics.contentDescription
+import androidx.compose.ui.semantics.semantics
+import androidx.compose.ui.text.style.TextDecoration
 import androidx.compose.ui.unit.dp
 import com.vik.todolistdemo.domain.model.ToDo

 @Composable
 fun ToDoListRow(item: ToDo, onDelete: () -> Unit, onEdit: () -> Unit, onToggle: () -> Unit) {
-
-    Card(
-        Modifier
-            .fillMaxWidth()
-            .padding(horizontal = 16.dp, vertical = 8.dp)
-    ) {
-
+    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
         Row(
-            Modifier
-                .padding(8.dp)
-                .fillMaxWidth(),
+            modifier = Modifier.fillMaxWidth().padding(8.dp),
             verticalAlignment = Alignment.CenterVertically,
-            horizontalArrangement = Arrangement.Absolute.SpaceBetween
         ) {
-            Text(
-                text = if (item.isDone) item.title + " \u2705" else item.title,
-                style = MaterialTheme.typography.bodyMedium,
-                color = Color.Black
+            Checkbox(
+                checked = item.isDone,
+                onCheckedChange = { onToggle() },
+                modifier = Modifier.semantics { contentDescription = "Complete ${item.title}" },
             )
-
-            Row {
-                IconButton(onClick = {
-                    onToggle()
-                }) {
-                    Icon(imageVector = Icons.Default.Check, "Toggle the item")
-                }
-                IconButton(onClick = {
-                    onEdit()
-                }) {
-                    Icon(imageVector = Icons.Default.Edit, "Edit the item")
-                }
-                IconButton(onClick = {
-                    onDelete()
-                }) {
-                    Icon(imageVector = Icons.Default.Delete, "Delete the item")
+            Column(Modifier.weight(1f).padding(vertical = 6.dp)) {
+                Text(
+                    text = item.title,
+                    style = MaterialTheme.typography.titleMedium,
+                    textDecoration = if (item.isDone) TextDecoration.LineThrough else null,
+                )
+                Text(
+                    text = item.category,
+                    style = MaterialTheme.typography.labelLarge,
+                    color = MaterialTheme.colorScheme.primary,
+                )
+                Text(
+                    text = item.dueDate?.let { "Due ${it.displayDate()}" } ?: "No due date",
+                    style = MaterialTheme.typography.bodySmall,
+                )
+                if (item.priority > 0f) {
+                    Text(
+                        text = "${priorityLabel(item.priority)} priority",
+                        style = MaterialTheme.typography.labelMedium,
+                        color = if (item.priority == 3f && !item.isDone) {
+                            MaterialTheme.colorScheme.error
+                        } else {
+                            MaterialTheme.colorScheme.onSurfaceVariant
+                        },
+                    )
                 }
             }
+            IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, "Edit ${item.title}") }
+            IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, "Delete ${item.title}") }
         }
     }
 }
```

</details>

<details>
<summary>ToDoUiState.kt · modified · +0 / −2</summary>

```diff
 package com.vik.todolistdemo.presentation.uistate

 import com.vik.todolistdemo.domain.model.ToDo

 data class ToDoUiState(
     val items: List<ToDo> = emptyList(),
-    val input: String = "",
-    val isLoading: Boolean = false
 )
```

</details>

<details>
<summary>ToDoListViewModel.kt · modified · +17 / −36</summary>

```diff
 package com.vik.todolistdemo.presentation.viewmodel

 import androidx.lifecycle.ViewModel
 import androidx.lifecycle.viewModelScope
 import com.vik.todolistdemo.domain.model.ToDo
 import com.vik.todolistdemo.domain.usecase.AddToDoUseCase
 import com.vik.todolistdemo.domain.usecase.DeleteToDoUseCase
 import com.vik.todolistdemo.domain.usecase.GetToDosUseCase
 import com.vik.todolistdemo.domain.usecase.UpdateToDoUseCase
 import com.vik.todolistdemo.presentation.uistate.ToDoUiState
 import kotlinx.coroutines.flow.MutableStateFlow
 import kotlinx.coroutines.flow.asStateFlow
 import kotlinx.coroutines.launch
+import java.time.LocalDate
 import java.util.UUID

 class ToDoListViewModel(
     private val addToDoUseCase: AddToDoUseCase,
     private val deleteToDoUseCase: DeleteToDoUseCase,
     private val updateToDoUseCase: UpdateToDoUseCase,
     private val getToDoUseCase: GetToDosUseCase,
-): ViewModel() {
+) : ViewModel() {
     private val _uiState = MutableStateFlow(ToDoUiState())
     val uiState = _uiState.asStateFlow()

-    fun onTextChange(text: String) {
-        _uiState.value = _uiState.value.copy(input = text)
-    }
-
     init {
-        observerTheToDos()
-    }
-
-    private fun observerTheToDos() {
         viewModelScope.launch {
-            getToDoUseCase().collect { list ->
-                _uiState.value = _uiState.value.copy(items = list)
+            getToDoUseCase().collect { items ->
+                _uiState.value = ToDoUiState(items = items)
             }
         }
     }

-    fun addToDo() {
+    fun saveTask(original: ToDo?, title: String, category: String, priority: Float, dueDate: LocalDate?) {
+        if (title.isBlank()) return
+        val task = ToDo(
+            id = original?.id ?: UUID.randomUUID().toString(),
+            title = title.trim(),
+            isDone = original?.isDone ?: false,
+            category = category.trim().ifBlank { "Personal" },
+            priority = priority,
+            dueDate = dueDate,
+        )
         viewModelScope.launch {
-            if(_uiState.value.input.isNotBlank()) {
-                val toDo = ToDo(id = generateId(), title = _uiState.value.input)
-                addToDoUseCase(toDo)
-                onTextChange("")
-            }
+            if (original == null) addToDoUseCase(task) else updateToDoUseCase(task)
         }
     }

-    private fun generateId(): String {
-        return UUID.randomUUID().toString()
-    }
-
     fun deleteToDo(item: ToDo) {
-        viewModelScope.launch {
-            deleteToDoUseCase(item)
-        }
+        viewModelScope.launch { deleteToDoUseCase(item) }
     }

     fun toggleToDo(item: ToDo) {
-        viewModelScope.launch {
-            updateToDoUseCase(item)
-        }
-    }
-
-    fun updateToDo(toDo: ToDo) {
-        viewModelScope.launch {
-            if(_uiState.value.input.isNotBlank()) {
-                updateToDoUseCase(toDo.copy(title = _uiState.value.input))
-                onTextChange("")
-            }
-        }
+        viewModelScope.launch { updateToDoUseCase(item.copy(isDone = !item.isDone)) }
     }
 }
```

</details>

<details>
<summary>ToDoEntity.kt · modified · +6 / −3</summary>

```diff
 package com.vik.todolistdemo.data.local

+import androidx.room.ColumnInfo
 import androidx.room.Entity
 import androidx.room.PrimaryKey

 @Entity(tableName = "todos")
 data class ToDoEntity(
-    @PrimaryKey
-    val id: String,
+    @PrimaryKey val id: String,
     val title: String,
-    val isDone: Boolean = false
+    val isDone: Boolean,
+    @ColumnInfo(defaultValue = "'Personal'") val category: String,
+    @ColumnInfo(defaultValue = "0") val priority: Float,
+    val dueDateEpochDay: Long?,
 )
```

</details>

<details>
<summary>Mapper.kt · modified · +17 / −6</summary>

```diff
 package com.vik.todolistdemo.data.mapper

 import com.vik.todolistdemo.data.local.ToDoEntity
 import com.vik.todolistdemo.domain.model.ToDo
+import java.time.LocalDate

-fun ToDoEntity.toDo(): ToDo {
-    return ToDo(id = id, title = title, isDone = isDone)
-}
+fun ToDoEntity.toDo() = ToDo(
+    id = id,
+    title = title,
+    isDone = isDone,
+    category = category,
+    priority = priority,
+    dueDate = dueDateEpochDay?.let { LocalDate.ofEpochDay(it) },
+)

-fun ToDo.toEntity(): ToDoEntity{
-    return ToDoEntity(id, title, isDone)
-}
+fun ToDo.toEntity() = ToDoEntity(
+    id = id,
+    title = title,
+    isDone = isDone,
+    category = category,
+    priority = priority,
+    dueDateEpochDay = dueDate?.toEpochDay(),
+)
```

</details>

<details>
<summary>ToDoDatabase.kt · modified · +14 / −2</summary>

```diff
 package com.vik.todolistdemo.data.local

 import androidx.room.Database
 import androidx.room.RoomDatabase
+import androidx.room.migration.Migration
+import androidx.sqlite.db.SupportSQLiteDatabase

-@Database(entities = [ToDoEntity::class], version = 1, exportSchema = false)
-abstract class ToDoDatabase: RoomDatabase() {
+@Database(entities = [ToDoEntity::class], version = 2, exportSchema = false)
+abstract class ToDoDatabase : RoomDatabase() {
     abstract fun getDao(): ToDoDao
+
+    companion object {
+        val MIGRATION_1_2 = object : Migration(1, 2) {
+            override fun migrate(db: SupportSQLiteDatabase) {
+                db.execSQL("ALTER TABLE todos ADD COLUMN category TEXT NOT NULL DEFAULT 'Personal'")
+                db.execSQL("ALTER TABLE todos ADD COLUMN priority REAL NOT NULL DEFAULT 0")
+                db.execSQL("ALTER TABLE todos ADD COLUMN dueDateEpochDay INTEGER")
+            }
+        }
+    }
 }
```

</details>

<details>
<summary>MainActivity.kt · modified · +3 / −1</summary>

```diff
 package com.vik.todolistdemo

 import android.os.Bundle
 import androidx.activity.ComponentActivity
 import androidx.activity.compose.setContent
 import androidx.activity.enableEdgeToEdge
 import androidx.compose.foundation.layout.fillMaxSize
 import androidx.compose.foundation.layout.padding
 import androidx.compose.material3.Scaffold
 import androidx.compose.material3.Text
 import androidx.compose.runtime.Composable
 import androidx.compose.ui.Modifier
 import androidx.compose.ui.tooling.preview.Preview
 import androidx.room.Room
 import com.vik.todolistdemo.data.local.ToDoDatabase
 import com.vik.todolistdemo.data.repository.ToDoRepositoryImpl
 import com.vik.todolistdemo.domain.usecase.AddToDoUseCase
 import com.vik.todolistdemo.domain.usecase.DeleteToDoUseCase
 import com.vik.todolistdemo.domain.usecase.GetToDosUseCase
 import com.vik.todolistdemo.domain.usecase.UpdateToDoUseCase
 import com.vik.todolistdemo.presentation.compose.ToDoListScreen
 import com.vik.todolistdemo.presentation.viewmodel.ToDoListViewModel
 import com.vik.todolistdemo.ui.theme.ToDoListTheme

 class MainActivity : ComponentActivity() {
     override fun onCreate(savedInstanceState: Bundle?) {
         super.onCreate(savedInstanceState)
         enableEdgeToEdge()
-        val database = Room.databaseBuilder(this, ToDoDatabase::class.java, "todo_db").build()
+        val database = Room.databaseBuilder(applicationContext, ToDoDatabase::class.java, "todo_db")
+            .addMigrations(ToDoDatabase.MIGRATION_1_2)
+            .build()
         val dao = database.getDao()
         val repository = ToDoRepositoryImpl(dao)
         val viewModel = ToDoListViewModel(
             addToDoUseCase = AddToDoUseCase(repository),
             deleteToDoUseCase = DeleteToDoUseCase(repository),
             updateToDoUseCase = UpdateToDoUseCase(repository),
             getToDoUseCase = GetToDosUseCase(repository),
         )
         setContent {
             ToDoListTheme {
                 Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                     ToDoListScreen(
                         modifier = Modifier.padding(innerPadding),
                         viewModel = viewModel
                     )
                 }
             }
         }
     }
 }

 @Composable
 fun Greeting(name: String, modifier: Modifier = Modifier) {
     Text(
         text = "Hello $name!",
         modifier = modifier
     )
 }

 @Preview(showBackground = true)
 @Composable
 fun GreetingPreview() {
     ToDoListTheme {
         Greeting("Android")
     }
 }
```

</details>

<details>
<summary>build.gradle.kts · modified · +2 / −1</summary>

```diff
 plugins {
     alias(libs.plugins.android.application)
     alias(libs.plugins.kotlin.android)
     alias(libs.plugins.kotlin.compose)
     id("kotlin-kapt")
     kotlin("kapt")
 }

 android {
     namespace = "com.vik.todolistdemo"
     compileSdk {
         version = release(36)
     }

     defaultConfig {
         applicationId = "com.vik.todolistdemo"
         minSdk = 24
         targetSdk = 36
         versionCode = 1
         versionName = "1.0"

         testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
     }

     buildTypes {
         release {
             isMinifyEnabled = false
             proguardFiles(
                 getDefaultProguardFile("proguard-android-optimize.txt"),
                 "proguard-rules.pro"
             )
         }
     }
     compileOptions {
+        isCoreLibraryDesugaringEnabled = true
         sourceCompatibility = JavaVersion.VERSION_11
         targetCompatibility = JavaVersion.VERSION_11
     }
     kotlinOptions {
         jvmTarget = "11"
     }
     buildFeatures {
         compose = true
     }
 }

 configurations.all {
     exclude(group = "com.intellij", module = "annotations")
 }

 dependencies {

-    implementation("androidx.room:room-compiler:2.6.1")
+    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")
     implementation("androidx.room:room-runtime:2.6.1")
     implementation("androidx.room:room-ktx:2.6.1")
     kapt("androidx.room:room-compiler:2.6.1")

     implementation(libs.androidx.core.ktx)
     implementation(libs.androidx.lifecycle.runtime.ktx)
     implementation(libs.androidx.activity.compose)
     implementation(platform(libs.androidx.compose.bom))
     implementation(libs.androidx.compose.ui)
     implementation(libs.androidx.compose.ui.graphics)
     implementation(libs.androidx.compose.ui.tooling.preview)
     implementation(libs.androidx.compose.material3)
     testImplementation(libs.junit)
     androidTestImplementation(libs.androidx.junit)
     androidTestImplementation(libs.androidx.espresso.core)
     androidTestImplementation(platform(libs.androidx.compose.bom))
     androidTestImplementation(libs.androidx.compose.ui.test.junit4)
     debugImplementation(libs.androidx.compose.ui.tooling)
     debugImplementation(libs.androidx.compose.ui.test.manifest)
     testImplementation(kotlin("test"))
 }
```

</details>

<details>
<summary>TaskMappingTest.kt · new · +36 / −0</summary>

```diff
+package com.vik.todolistdemo
+
+import com.vik.todolistdemo.data.mapper.toDo
+import com.vik.todolistdemo.data.mapper.toEntity
+import com.vik.todolistdemo.domain.model.ToDo
+import org.junit.Assert.assertEquals
+import org.junit.Assert.assertNull
+import org.junit.Test
+import java.time.LocalDate
+
+class TaskMappingTest {
+    @Test
+    fun defaultsSurviveRoundTrip() {
+        val task = ToDo(id = "1", title = "Read")
+        val stored = task.toEntity()
+        assertEquals("Personal", stored.category)
+        assertEquals(0f, stored.priority, 0f)
+        assertNull(stored.dueDateEpochDay)
+        assertEquals(task, stored.toDo())
+    }
+
+    @Test
+    fun completionAndDateRemovalPreserveCustomFields() {
+        val task = ToDo(
+            id = "2",
+            title = "Submit project",
+            category = "College",
+            priority = 3f,
+            dueDate = LocalDate.of(2028, 2, 29),
+        )
+        val completed = task.toEntity().toDo().copy(isDone = true)
+        assertEquals(task.copy(isDone = true), completed.toEntity().toDo())
+        val cleared = completed.copy(dueDate = null)
+        assertEquals(cleared, cleared.toEntity().toDo())
+    }
+}
```

</details>

<details>
<summary>TaskMigrationTest.kt · new · +61 / −0</summary>

```diff
+package com.vik.todolistdemo
+
+import android.content.Context
+import androidx.room.Room
+import androidx.test.platform.app.InstrumentationRegistry
+import com.vik.todolistdemo.data.local.ToDoDatabase
+import com.vik.todolistdemo.data.mapper.toDo
+import com.vik.todolistdemo.data.mapper.toEntity
+import com.vik.todolistdemo.domain.model.ToDo
+import kotlinx.coroutines.flow.first
+import kotlinx.coroutines.runBlocking
+import org.junit.Assert.assertEquals
+import org.junit.Test
+import java.time.LocalDate
+import java.util.UUID
+
+class TaskMigrationTest {
+    @Test
+    fun upgradePreservesTasksAndSavesNewFields() {
+        val context = InstrumentationRegistry.getInstrumentation().targetContext
+        val name = "migration-${UUID.randomUUID()}.db"
+        fun openDatabase() = Room.databaseBuilder(context, ToDoDatabase::class.java, name)
+            .addMigrations(ToDoDatabase.MIGRATION_1_2)
+            .build()
+
+        try {
+            context.openOrCreateDatabase(name, Context.MODE_PRIVATE, null).use { db ->
+                db.execSQL(
+                    "CREATE TABLE todos (id TEXT NOT NULL PRIMARY KEY, " +
+                        "title TEXT NOT NULL, isDone INTEGER NOT NULL)",
+                )
+                db.execSQL("INSERT INTO todos VALUES ('1', 'Read', 1)")
+                db.version = 1
+            }
+            val original = ToDo("1", "Read", isDone = true)
+            val edited = original.copy(
+                category = "Books",
+                priority = 2f,
+                dueDate = LocalDate.of(2028, 2, 29),
+            )
+            runBlocking {
+                val db = openDatabase()
+                try {
+                    val dao = db.getDao()
+                    assertEquals(original, dao.getToDos().first().single().toDo())
+                    dao.update(edited.toEntity())
+                } finally {
+                    db.close()
+                }
+                val reopened = openDatabase()
+                try {
+                    assertEquals(edited, reopened.getDao().getToDos().first().single().toDo())
+                } finally {
+                    reopened.close()
+                }
+            }
+        } finally {
+            context.deleteDatabase(name)
+        }
+    }
+}
```

</details>
