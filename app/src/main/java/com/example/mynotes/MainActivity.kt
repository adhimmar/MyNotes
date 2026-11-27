package com.example.mynotes

import android.R
import android.app.AlertDialog
import android.content.ClipData
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.example.mynotes.ui.theme.MyNotesTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    private val notesViewModel: NotesViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        var showAddNoteDialog by mutableStateOf(false)
        setContent {

            MyNotesTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    text = "My Notes",
                                    style = MaterialTheme.typography.headlineSmall
                                )
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    },
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = {
                                showAddNoteDialog = true
                            },
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Add Note"
                            )
                        }
                    }
                    ) { innerPadding ->
                    NotesHomeScreen(
                        notesViewModel = notesViewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
                if(showAddNoteDialog){
                    AddNoteDialog(
                        notesViewModel = notesViewModel,
                        onDismiss = {
                            showAddNoteDialog = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NotesHomeScreen(
    notesViewModel: NotesViewModel,
    modifier: Modifier = Modifier) {
    val notes by notesViewModel.notes.collectAsState()
    LazyColumn(
        modifier = modifier.fillMaxSize(),

        contentPadding = PaddingValues(16.dp)
    ) {
        if(notes.isEmpty())
        item {
            Text(
                text = "No Notes Available!",
                style = MaterialTheme.typography.headlineSmall
            )

            Text(
                text = "Tap + Button to create new Notes",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)

            )
        }
        else{
            items(
                items = notes,
                key = {note -> note.id}
            ){
                note ->
                NoteCard(
                    note = note,
                    onDelete = {
                        notesViewModel.deleteNote(note.id)
                    })
            }
        }

    }

}

@Composable
fun NoteCard(
    note: Note,
    onDelete: () -> Unit
){
    var showDeleteDialog by remember {
        mutableStateOf(false)
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = note.title,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = note.body,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = "Created: ${formateNoteDate(note.createAt)}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 12.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = {
                        showDeleteDialog = true
                    }
                ) {
                    Text("Delete")
                }
            }

        }
    }
    if(showDeleteDialog){
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            title = {
                Text("Delete Note?")
            },
            text = {
                Text("Are You Sure You Want to Delete This Note?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete()
                        showDeleteDialog = false
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun formateNoteDate(timestamp: Long): String{
    val formatter = SimpleDateFormat(
        "dd MMM yyyy, hh mm a",
        Locale.getDefault()
    )
    return formatter.format(Date(timestamp))
}

@Composable
fun AddNoteDialog(
    notesViewModel: NotesViewModel,
    onDismiss: () -> Unit
){
    var title by remember { mutableStateOf("")}
    var body by remember { mutableStateOf("") }
    AlertDialog(
        properties = DialogProperties(
            dismissOnClickOutside = false
        ),
        onDismissRequest = onDismiss,
        title = {
            Text(text = "Add New Note")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        if(it.length <= 50){
                            title = it
                        }

                    },
                    label = {
                        Text("Note Title")
                    },
                    singleLine = true,
                    supportingText = {
                        Text("${title.length}/50")
                    }
                )
                OutlinedTextField(
                    value = body,
                    onValueChange = {
                        body = it
                    },
                    label = {
                        Text("Note Description")
                    },
                    modifier = Modifier.padding(top = 12.dp),
                    minLines = 3
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if(title.isNotBlank() && body.isNotBlank()){
                        notesViewModel.addNote(
                            title = title.trim(),
                            body = body.trim()
                        )
                        onDismiss()
                    }
                }
            ) {
                Text("Add Note")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}
