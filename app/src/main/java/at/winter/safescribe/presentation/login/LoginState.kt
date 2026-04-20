package at.winter.safescribe.presentation.login

import at.winter.safescribe.firebase.auth.LoginStatus

data class LoginState(
    val loginStatus: LoginStatus = LoginStatus.autoLoginRunning
)
