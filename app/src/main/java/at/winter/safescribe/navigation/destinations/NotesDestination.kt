package at.winter.safescribe.navigation.destinations

import kotlinx.serialization.Serializable

object NotesDestination {
    @Serializable
    object ListScreen

    @Serializable
    data class DetailScreen(val noteId: Int?)
}