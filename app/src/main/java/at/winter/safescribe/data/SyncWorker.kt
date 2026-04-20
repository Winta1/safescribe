package at.winter.safescribe.data

import android.content.Context
import android.util.Log
import androidx.room.Room
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class SyncWorker(
    val context: Context,
    val workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val db = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "appDatabase"
        ).build()

        return try {
            val notes = db.notesDao.getNotesSuspend()
            FirebaseRepository().saveData(notes)
            Result.success()
        } catch (e: Exception) {
            Log.e("SyncWorker", "Error syncing data: ${e.message}")
            Result.retry()
        }
    }
}
