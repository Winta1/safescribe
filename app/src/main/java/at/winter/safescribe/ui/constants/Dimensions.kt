package at.winter.safescribe.ui.constants

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

sealed class FontSize(val sp: TextUnit) {
    data object BodySmall: FontSize(12.sp)
    data object BodyMedium: FontSize(15.sp)
    data object BodyLarge: FontSize(22.sp)
    data object HeadingMedium: FontSize(20.sp)
    data object HeadingLarge: FontSize(36.sp)
    data object TitleSmall: FontSize(17.sp)
    data object SubtitleSmall: FontSize(13.sp)
    data object ButtonPrimary: FontSize(20.sp)
    data object TextButton: FontSize(15.sp)
}

sealed class Dimen(val dp: Dp) {
    data object BodyLargeToTitleLarge: Dimen(16.dp)
    data object Standard: Dimen(16.dp)
    data object Small: Dimen(8.dp)
    data object Large: Dimen(32.dp)
    data object ExtraLarge: Dimen(54.dp)
}