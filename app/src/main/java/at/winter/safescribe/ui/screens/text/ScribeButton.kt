package at.winter.safescribe.ui.screens.text

import androidx.compose.material3.Button
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun ScribeButtonPrimary(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Button(
        onClick = onClick,
        modifier = modifier
    ){
        ScribeTextButtonPrimary(text)
    }
}

@Composable
fun ScribeTextButton(
    text: String,
    modifier: Modifier = Modifier,
    fontColor: Color? = null,
    onClick: () -> Unit
){
    TextButton(
        onClick = onClick,
        modifier = modifier
    ) {
        ScribeTextTextButton(text, color = fontColor)
    }
}