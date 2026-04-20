package at.winter.safescribe.presentation.notes.details

sealed interface NotesDetailEvent {
    object SaveNote: NotesDetailEvent
    data class DeleteNote(val id: Int): NotesDetailEvent
    data class UpdateContent(val content: String): NotesDetailEvent
    data class UpdateTitle(val title: String): NotesDetailEvent
}