package at.winter.safescribe.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao {
    @Upsert
    suspend fun upsertNote(note: Note)

    @Upsert
    suspend fun upsertNotes(note: List<Note>)

    @Query("SELECT * FROM notes WHERE id IN (:ids)")
    suspend fun getExistingNotes(ids: List<Int>): List<Note>

    @Transaction
    suspend fun insertAndUpdateIfNewer(entities: List<Note>) {
        if (entities.isEmpty()) return

        val ids = entities.map { it.id }

        val existingNotes = getExistingNotes(ids).associateBy { it.id }

        val filteredEntities = entities.filter { newNote ->
            val existingNote = existingNotes[newNote.id]
            existingNote == null || newNote.unixTimestamp > existingNote.unixTimestamp
        }

        if (filteredEntities.isNotEmpty()) {
            upsertNotes(filteredEntities)
        }
    }

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNote(id: Int)

    @Delete
    suspend fun deleteNotes(note: List<Note>)

    @Query("SELECT * FROM notes WHERE id = :id")
    fun getNote(id: Int): Flow<Note>

    @Query("SELECT * FROM notes WHERE id = :id")
    fun getNoteWithoutFlow(id: Int): Note

    @Query("SELECT * FROM notes ORDER BY unixTimestamp DESC")
    fun getNotes(): Flow<List<Note>>

    @Query("SELECT * FROM notes")
    suspend fun getNotesSuspend(): List<Note>

    @Query("SELECT * FROM notes WHERE id = :id")
    fun getNoteSuspend(id: Int): Note
}