package at.winter.safescribe.ui.screens.notesdetail.components

import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import at.winter.safescribe.ui.constants.FontSize

@Composable
fun NotesDetailEditableTitle(title: String, onValueChange: (String) -> Unit) {
    BasicTextField(
        textStyle = TextStyle(fontSize = FontSize.HeadingMedium.sp, color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.Bold),
        cursorBrush = SolidColor(MaterialTheme.colorScheme.onPrimaryContainer),
        singleLine = true,
        value = title,
        onValueChange = onValueChange,
    )
}