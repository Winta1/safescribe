package at.winter.safescribe.ui.screens.login.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import at.winter.safescribe.firebase.auth.LoginStatus
import at.winter.safescribe.presentation.login.LoginEvent
import at.winter.safescribe.ui.screens.text.ScribeButtonPrimary
import at.winter.safescribe.ui.screens.text.ScribeTextBodyMedium
import at.winter.safescribe.ui.screens.text.ScribeTextButton

@Composable
fun LoginScreenLoginButton(loginStatus: LoginStatus, onLoginPressed: (LoginEvent) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedContent(loginStatus, label = "Animated Login Content") { status ->
            when (status) {
                in LoginStatus.runningStatus -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        ScribeTextBodyMedium("Logging in ...")
                        CircularProgressIndicator()
                    }

                }
                !in LoginStatus.successfulStatus -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        ScribeButtonPrimary("Login with Google") {
                            onLoginPressed(LoginEvent.LogInWithGooglePressed)
                        }
                        ScribeTextButton("Continue without Login") {
                            onLoginPressed(LoginEvent.AnonymousLoginPressed)
                        }
                    }
                }
                else -> {

                }
            }
        }
    }
}