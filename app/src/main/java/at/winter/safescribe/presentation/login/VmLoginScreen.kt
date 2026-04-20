package at.winter.safescribe.presentation.login

import android.app.Application
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import at.winter.safescribe.data.AppDatabase
import at.winter.safescribe.data.FirebaseRepository
import at.winter.safescribe.data.NotesDao
import at.winter.safescribe.firebase.auth.GoogleSignInHelper
import at.winter.safescribe.firebase.auth.LoginStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import javax.inject.Inject

@HiltViewModel
class VmLoginScreen @Inject constructor(
    private val context: Application,
    private val notesDao: NotesDao
): ViewModel() {
    val state = MutableStateFlow(LoginState())

    fun onEvent(event: LoginEvent){
        when (event) {
            LoginEvent.LogInWithGooglePressed -> {
                viewModelScope.launch {
                    state.update { it.copy(
                        loginStatus = LoginStatus.manualLoginRunning
                    ) }
                    val result = GoogleSignInHelper().signInWithGoogleButtonAction(
                        context = context
                    )
                    if (result == LoginStatus.manualLoginSuccess) {
                        loadSyncedData()
                    }
                    state.update { it.copy(
                        loginStatus = result
                    ) }
                }
            }
            is LoginEvent.AutoLoginComplete -> {
                loadSyncedData()
                state.update { it.copy(
                    loginStatus = event.loginStatus
                ) }
            }
            is LoginEvent.AnonymousLoginPressed -> {
                viewModelScope.launch {
                    state.update { it.copy(
                        loginStatus = LoginStatus.anonymousLoginRunning
                    ) }
                    state.update { it.copy(
                        loginStatus = LoginStatus.anonymousLoginSuccess
                    ) }
                }
            }
        }
    }

    @OptIn(DelicateCoroutinesApi::class)
    private fun loadSyncedData() {
        GlobalScope.launch(Dispatchers.Default) {
            try {
                withTimeout(10000L) {
                    FirebaseRepository().receiveData()?.let {
                                notesDao.insertAndUpdateIfNewer(it)
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.i("VmLoginScreen", "loadSyncedData coroutine canceled after 10000ms")
            } catch (ex: Exception) {
                Log.e("VmLoginScreen", "Error occurred whilst fetching data: $ex")
            }
        }
    }
}