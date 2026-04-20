package at.winter.safescribe.ui.screens.text

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import at.winter.safescribe.ui.constants.FontSize

// region Heading

@Composable
fun ScribeTextHeadingLarge(
    text: String,
    centered: Boolean = false,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.HeadingLarge.sp,
        fontWeight = FontWeight.ExtraBold,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start,
        modifier = modifier
    )
}

@Composable
fun ScribeTextHeadingMedium(
    text: String,
    centered: Boolean = false,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.HeadingMedium.sp,
        fontWeight = FontWeight.ExtraBold,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start,
        modifier = modifier
    )
}

// endregion

// region Title

@Composable
fun ScribeTextTitleSmall(
    text: String,
    centered: Boolean = false,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.TitleSmall.sp,
        fontWeight = FontWeight.Bold,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start,
        modifier = modifier
    )
}

@Composable
fun ScribeTextSubtitleSmall(
    text: String,
    centered: Boolean = false,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.SubtitleSmall.sp,
        fontWeight = FontWeight.Thin,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start,
        modifier = modifier
    )
}

// endregion

// region Body
@Composable
fun ScribeTextBodyLarge(
    text: String,
    centered: Boolean = false,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.BodyLarge.sp,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start,
        modifier = modifier
    )
}

@Composable
fun ScribeTextBodyMedium(
    text: String,
    centered: Boolean = false,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.BodyMedium.sp,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start,
        modifier = modifier
    )
}

@Composable
fun ScribeTextBodySmall(
    text: String,
    centered: Boolean = false,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.BodySmall.sp,
        textAlign = if (centered) TextAlign.Center else TextAlign.Start,
        modifier = modifier
    )
}

// endregion

// region ButtonText
@Composable
fun ScribeTextButtonPrimary(
    text: String,
    modifier: Modifier = Modifier
){
    Text(
        text,
        fontSize = FontSize.ButtonPrimary.sp,
        textAlign = TextAlign.Center,
        modifier = modifier
    )
}

@Composable
fun ScribeTextTextButton(
    text: String,
    modifier: Modifier = Modifier,
    color: Color? = null
){
    if (color != null) {
        Text(
            text,
            fontSize = FontSize.TextButton.sp,
            textAlign = TextAlign.Center,
            color = color,
            modifier = modifier
        )
    } else {
        Text(
            text,
            fontSize = FontSize.TextButton.sp,
            textAlign = TextAlign.Center,
            modifier = modifier
        )
    }
}
// endregion