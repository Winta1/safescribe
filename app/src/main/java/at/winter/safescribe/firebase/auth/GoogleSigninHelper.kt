package at.winter.safescribe.firebase.auth

import android.content.Context
import android.util.Log
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import at.winter.safescribe.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.tasks.await

class GoogleSignInHelper {
    suspend fun signInWithGoogleBottomSheet(context: Context): LoginStatus {
        try {
            // instantiate a google sign in request
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(true)
                .setAutoSelectEnabled(true)
                .setServerClientId(context.getString(R.string.default_web_client_id))
                .build()

            // instantiate a credentials request
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val result = CredentialManager.create(context).getCredential(
                request = request,
                context = context
            )

            CurrentFirebaseUser.setCurrentFirebaseUser(result.credential)

            return LoginStatus.autoLoginSuccess
        } catch (ex: Exception) {
            Log.e("GoogleSignInHelper","signInWithGoogle Failed: $ex")
            return LoginStatus.autoLoginFailed
        }
    }

    suspend fun signInWithGoogleButtonAction(context: Context): LoginStatus {
        try {
            val signInWithGoogleOption = GetSignInWithGoogleOption
                .Builder(serverClientId = context.getString(R.string.default_web_client_id))
                .setNonce("") // Send Random Nonce for every time calling to mitigate Replay attacks
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(signInWithGoogleOption)
                .build()

            val result = CredentialManager.create(context).getCredential(
                request = request,
                context = context
            )
            CurrentFirebaseUser.setCurrentFirebaseUser(result.credential)

            return LoginStatus.manualLoginSuccess
        } catch (ex: Exception) {
            Log.e("GoogleSignInHelper","signInWithGoogle Failed: $ex")
            return LoginStatus.manualLoginFailed
        }
    }

    suspend fun signInAnonymously(): LoginStatus {
        try {
            val authTask = Firebase.auth.signInAnonymously()
            authTask.await()
            return LoginStatus.anonymousLoginSuccess
        } catch (ex: Exception) {
            Log.e("GoogleSignInHelper","signInAnonymously Failed: $ex")
            return LoginStatus.anonymousLoginFailed
        }
    }
}
