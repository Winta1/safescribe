package at.winter.safescribe.ui.screens.noteslist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import at.winter.safescribe.presentation.notes.list.NotesListState
import at.winter.safescribe.ui.screens.noteslist.components.AddNoteButton
import at.winter.safescribe.ui.screens.noteslist.components.NotesList
import at.winter.safescribe.ui.screens.noteslist.components.NotesListTopAppBar

@ExperimentalMaterial3Api
@Composable
fun NotesListScreen(
    state: NotesListState,
    onNoteSelected: (selectedNoteId: Int) -> Unit,
    onAddNoteClicked: () -> Unit
){
    Scaffold (
        topBar = {
            NotesListTopAppBar()
        },
        floatingActionButton = {
            AddNoteButton(onAddNoteClicked)
        },
        modifier = Modifier.fillMaxSize()
    ){ paddingValues ->
        Column(Modifier.padding(paddingValues).fillMaxSize()){
            NotesList(state.noteList, onItemSelected = onNoteSelected)
        }
    }
}

@Preview(showBackground = true)
@ExperimentalMaterial3Api
@Composable
fun Preview() {
    NotesListScreen(
        state = NotesListState(),
        onNoteSelected = {},
        onAddNoteClicked = {}
    )
}