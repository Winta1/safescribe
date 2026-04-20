package at.winter.safescribe.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Note::class],
    version = 1,
)
abstract class AppDatabase: RoomDatabase() {
    abstract val notesDao: NotesDao
}