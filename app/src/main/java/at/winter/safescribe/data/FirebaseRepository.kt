package at.winter.safescribe.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

class FirebaseRepository {
    suspend fun saveData(noteList: List<Note>){
        Firebase.auth.currentUser?.uid?.let {
            val documentPath: String = it
            val data = noteList.toFirebaseObject()
            Firebase.firestore.collection("notes")
                .document(documentPath)
                .set(data)
                .await()
        }
    }

    suspend fun receiveData(): List<Note>? {
        Firebase.auth.currentUser?.uid?.let {
            val documentPath: String = it
            val documentSnapshot = Firebase.firestore.collection("notes")
                .document(documentPath)
                .get()
                .await()

            try {
                documentSnapshot.data?.let { data ->
                    val notes = data["notes"] as? List<HashMap<String, Any>> ?: return null
                    return notes.mapNotNull {
                        val id = (it["id"] as? Number)?.toInt() ?: return@mapNotNull null
                        val title = it["title"] as? String ?: return@mapNotNull null
                        val content = it["content"] as? String ?: return@mapNotNull null
                        val unixTimestamp = (it["unixTimestamp"] as? Number)?.toLong() ?: return@mapNotNull null

                        Note(
                            id = id,
                            title = title,
                            content = content,
                            unixTimestamp = unixTimestamp
                        )
                    }
                }
            } catch (ex: Exception) {
                Log.e("FirebaseRepository", "Failed parsing data from firebase: ${documentSnapshot.data} \n\n with error \n\n$ex")
            }
        }
        return null
    }
}

fun List<Note>.toFirebaseObject(): HashMap<String, Any> {
    return hashMapOf(
        "notes" to this.map { it.toFirebaseObject() }
    )
}
