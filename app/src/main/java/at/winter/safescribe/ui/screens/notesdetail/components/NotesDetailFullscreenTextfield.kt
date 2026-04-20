package at.winter.safescribe.ui.screens.notesdetail.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import at.winter.safescribe.ui.constants.Dimen
import at.winter.safescribe.ui.constants.FontSize

@Composable
fun NotesDetailMainTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier){
        BasicTextField(
            textStyle = TextStyle(fontSize = FontSize.BodyLarge.sp, color = MaterialTheme.colorScheme.onSurface),
            singleLine = false,
            cursorBrush = SolidColor(MaterialTheme.colorScheme.onSurface),
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxSize()
                .padding(Dimen.Standard.dp)
        )
    }
}