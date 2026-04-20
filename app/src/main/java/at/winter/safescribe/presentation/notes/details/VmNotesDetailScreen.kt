package at.winter.safescribe.presentation.notes.details

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import at.winter.safescribe.data.NotesDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VmNotesDetailScreen  @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val notesDao: NotesDao
): ViewModel() {

    private val navArgNoteId: Int? = savedStateHandle["noteId"]

    private val _state = MutableStateFlow(NotesDetailState())
    val state = _state.onStart {
        viewModelScope.launch(Dispatchers.IO) {
            navArgNoteId?.let { noteId ->
                _state.update { state ->
                    state.copy(
                        note = notesDao.getNoteWithoutFlow(noteId)
                    )
                }
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), NotesDetailState())

    fun onEvent(event: NotesDetailEvent) {
        when (event) {
            NotesDetailEvent.SaveNote -> {
                viewModelScope.launch {
                    notesDao.upsertNote(_state.value.note)
                }
            }
            is NotesDetailEvent.DeleteNote -> {
                viewModelScope.launch {
                    notesDao.deleteNote(event.id)
                }
            }

            is NotesDetailEvent.UpdateContent -> {
                _state.update {
                    it.copy(
                        note = it.note.copy(content = event.content)
                    )
                }
            }
            is NotesDetailEvent.UpdateTitle -> {
                _state.update {
                    it.copy(
                        note = it.note.copy(title = event.title)
                    )
                }
            }
        }
    }
}