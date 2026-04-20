package at.winter.safescribe.presentation.notes.list

import at.winter.safescribe.data.Note

data class NotesListState(
    val noteList:List<Note> = emptyList()
)