package at.winter.safescribe.presentation.login

import at.winter.safescribe.firebase.auth.LoginStatus

sealed interface LoginEvent {
    object LogInWithGooglePressed: LoginEvent
    data class AutoLoginComplete(val loginStatus: LoginStatus): LoginEvent
    object AnonymousLoginPressed: LoginEvent
}