package at.winter.safescribe.presentation.notes.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import at.winter.safescribe.data.NotesDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class VmNotesListScreen  @Inject constructor(
    private val notesDao: NotesDao
): ViewModel() {
    private val _state: MutableStateFlow<NotesListState> = MutableStateFlow(NotesListState())
    private val _notesList = notesDao.getNotes()
    val state = combine(_state, _notesList) { state, notesList ->
        state.copy(
            noteList = notesList
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NotesListState())

}
