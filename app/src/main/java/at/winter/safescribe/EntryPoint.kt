package at.winter.safescribe

import android.annotation.SuppressLint
import android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import at.winter.safescribe.data.SyncWorker
import at.winter.safescribe.navigation.Navigation
import at.winter.safescribe.ui.theme.SafeScribeTheme
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("SourceLockedOrientationActivity")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = SCREEN_ORIENTATION_PORTRAIT
        enableEdgeToEdge()
        Firebase.firestore.persistentCacheIndexManager?.disableIndexAutoCreation()
        setContent {
            SafeScribeTheme {
                Navigation()
            }
        }
    }

    override fun onStop() {
        super.onStop()
        scheduleSync()
    }

    private fun scheduleSync() {
        val workRequest = OneTimeWorkRequestBuilder<SyncWorker>().build()
        WorkManager.getInstance(applicationContext).enqueue(workRequest)
    }
}