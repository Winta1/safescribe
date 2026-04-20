package at.winter.safescribe.ui.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import at.winter.safescribe.firebase.auth.CurrentFirebaseUser
import at.winter.safescribe.firebase.auth.GoogleSignInHelper
import at.winter.safescribe.firebase.auth.LoginStatus
import at.winter.safescribe.presentation.login.LoginEvent
import at.winter.safescribe.presentation.login.LoginState
import at.winter.safescribe.ui.constants.Dimen
import at.winter.safescribe.ui.screens.login.components.LoginScreenFooter
import at.winter.safescribe.ui.screens.login.components.LoginScreenInfoSection
import at.winter.safescribe.ui.screens.login.components.LoginScreenLoginButton
import at.winter.safescribe.ui.screens.login.components.LoginScreenTitle
import at.winter.safescribe.ui.theme.SafeScribeTheme

@Composable
fun LoginScreen(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit,
    onLoggedIn: () -> Unit
){
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        if (CurrentFirebaseUser.isAuthorized) {
            onEvent(LoginEvent.AutoLoginComplete(LoginStatus.autoLoginSuccess))
        } else {
            val result = GoogleSignInHelper().signInWithGoogleBottomSheet(
                context = context
            )
            onEvent(LoginEvent.AutoLoginComplete(result))

        }
    }

    LaunchedEffect(state.loginStatus) {
        if (state.loginStatus.isSuccessful) {
            onLoggedIn()
        }
    }

    Scaffold(Modifier.fillMaxSize()) { paddingValues ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Dimen.ExtraLarge.dp),
                modifier = Modifier
                    .align(alignment = Alignment.Center)
                    .padding(horizontal = Dimen.Standard.dp)
            ){
                LoginScreenTitle()
                LoginScreenInfoSection()
                LoginScreenLoginButton(state.loginStatus, onLoginPressed = onEvent)
            }
            LoginScreenFooter()
        }

    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    SafeScribeTheme {
        LoginScreen(LoginState().copy(loginStatus = LoginStatus.autoLoginFailed), {}, {})
    }
}