package at.winter.safescribe.ui.screens.login.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import at.winter.safescribe.ui.constants.Dimen
import at.winter.safescribe.ui.components.ScribeTextBodyMedium
import at.winter.safescribe.ui.components.ScribeTextHeadingLarge
import at.winter.safescribe.ui.components.ScribeTextHeadingMedium

@Composable
fun LoginScreenInfoSection(){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Dimen.Standard.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = Dimen.BodyLargeToTitleLarge.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Dimen.Standard.dp)
        ) {
            ScribeTextHeadingLarge("\uD83D\uDD12")
            Column(verticalArrangement = Arrangement.spacedBy(Dimen.Small.dp)) {
                ScribeTextHeadingMedium("Zero-Knowledge Security")
                ScribeTextBodyMedium("Your notes are end-to-end encrypted before they reach Firestore.")
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Dimen.Standard.dp)
        ) {
            ScribeTextHeadingLarge("\uD83D\uDEE1\uFE0F")
            Column(verticalArrangement = Arrangement.spacedBy(Dimen.Small.dp)) {
                ScribeTextHeadingMedium("Strong Encryption")
                ScribeTextBodyMedium("Every note is protected with advanced encryption algorithms.")
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Dimen.Standard.dp)
        ) {
            ScribeTextHeadingLarge("\uD83D\uDCBE")
            Column(verticalArrangement = Arrangement.spacedBy(Dimen.Small.dp)) {
                ScribeTextHeadingMedium("Locally Encrypted Storage")
                ScribeTextBodyMedium("Even offline, your notes remain safe with device-level encryption.")
            }
        }
    }
}