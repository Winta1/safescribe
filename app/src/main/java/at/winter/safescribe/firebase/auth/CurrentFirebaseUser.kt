package at.winter.safescribe.firebase.auth

import androidx.credentials.Credential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.tasks.await

object CurrentFirebaseUser {
    var isAuthorized: Boolean = false
        get() {
            return Firebase.auth.currentUser != null
        }
        private set

    suspend fun setCurrentFirebaseUser(credential: Credential) {
        if (credential.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            val idToken = GoogleIdTokenCredential.createFrom(credential.data)
            val firebaseCredential = GoogleAuthProvider.getCredential(idToken.idToken, null)
            val authTask = Firebase.auth.signInWithCredential(firebaseCredential)
            authTask.await()
        }
    }
}