package at.winter.safescribe.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import at.winter.safescribe.R

@Composable
fun ScribeNavigateBackIcon(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clickable { onClick() }
            .size(40.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.baseline_arrow_back_24),
            contentDescription = "Add new Note",
            modifier = Modifier.align(Alignment.Center)
        )
    }
}