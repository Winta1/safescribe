package at.winter.safescribe.ui.screens.notesdetail

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import at.winter.safescribe.presentation.notes.details.NotesDetailEvent
import at.winter.safescribe.presentation.notes.details.NotesDetailState
import at.winter.safescribe.ui.components.ScribeNavigateBackIcon
import at.winter.safescribe.ui.screens.notesdetail.components.NotesDetailEditableTitle
import at.winter.safescribe.ui.screens.notesdetail.components.NotesDetailMainTextField
import at.winter.safescribe.ui.components.ScribeTextButton
import at.winter.safescribe.ui.theme.SafeScribeTheme

@ExperimentalMaterial3Api
@Composable
fun NotesDetailScreen(
    state: NotesDetailState,
    onEvent: (NotesDetailEvent) -> Unit,
    navigateBack: () -> Unit
){
    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    NotesDetailEditableTitle(state.note.title) { onEvent(NotesDetailEvent.UpdateTitle(it)) }
                },
                navigationIcon = {
                    ScribeNavigateBackIcon { navigateBack() }
                },
                actions = {
                    if (state.isInEditMode) {
                        ScribeTextButton("Delete", fontColor = MaterialTheme.colorScheme.error) {
                            onEvent(NotesDetailEvent.DeleteNote(state.note.id))
                            navigateBack()
                        }
                    }
                    ScribeTextButton("Save") {
                        onEvent(NotesDetailEvent.SaveNote)
                        navigateBack()
                    }
                }
            )
        },
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->
        NotesDetailMainTextField(
            value = state.note.content,
            onValueChange = { onEvent(NotesDetailEvent.UpdateContent(it)) },
            modifier = Modifier.fillMaxSize().padding(paddingValues)
        )
    }
}

@ExperimentalMaterial3Api
@Preview(showBackground = true)
@Composable
fun Preview() {
    SafeScribeTheme {
        NotesDetailScreen(NotesDetailState(), {}, {})
    }
}