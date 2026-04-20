package at.winter.safescribe.ui.screens.login.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import at.winter.safescribe.ui.constants.Dimen
import at.winter.safescribe.ui.components.ScribeTextBodyLarge
import at.winter.safescribe.ui.components.ScribeTextHeadingLarge

@Composable
fun LoginScreenTitle() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ScribeTextHeadingLarge("Welcome to,", centered = true)
        ScribeTextHeadingLarge("SafeScribe", centered = true)
        ScribeTextBodyLarge(
            "Your safe place to take Notes not everybody should read.",
            centered = true,
            modifier = Modifier.padding(top = Dimen.BodyLargeToTitleLarge.dp)
        )
    }
}