package at.winter.safescribe.presentation.notes.details

import at.winter.safescribe.data.Note

data class NotesDetailState(
    val note: Note = Note()
) {
    val isInEditMode: Boolean
        get() {
            return note.id != 0
        }
}
