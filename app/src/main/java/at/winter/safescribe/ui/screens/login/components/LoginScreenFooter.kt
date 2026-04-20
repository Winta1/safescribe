package at.winter.safescribe.ui.screens.login.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import at.winter.safescribe.ui.constants.Dimen
import at.winter.safescribe.ui.components.ScribeTextBodySmall

@Composable
fun BoxScope.LoginScreenFooter() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .align(alignment = Alignment.BottomCenter)
    ){
        ScribeTextBodySmall(
            "By continuing and using the application you agree General Terms and Conditions of SafeScribe. ",
            modifier = Modifier.padding(top = Dimen.BodyLargeToTitleLarge.dp).padding(horizontal = Dimen.Large.dp),
            centered = true
        )
    }
}