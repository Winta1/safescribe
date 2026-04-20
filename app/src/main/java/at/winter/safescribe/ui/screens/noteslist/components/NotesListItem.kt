package at.winter.safescribe.ui.screens.noteslist.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import at.winter.safescribe.data.Note
import at.winter.safescribe.ui.components.ScribeTextBodySmall
import at.winter.safescribe.ui.components.ScribeTextSubtitleSmall
import at.winter.safescribe.ui.components.ScribeTextTitleSmall
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LazyStaggeredGridItemScope.NotesListItem(note: Note, onClick: () -> Unit) {
    Column(
        Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .animateItem()
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
            ScribeTextTitleSmall(note.title)
            ScribeTextSubtitleSmall(formatDateHeader(note.unixTimestamp), modifier = Modifier.absoluteOffset(y = (-5).dp))
        }
        ScribeTextBodySmall(note.content)
    }
}

// Function to format date header
fun formatDateHeader(date: Long): String {
    return SimpleDateFormat("EEEE, MMM d", Locale.getDefault()).format(Date(date))
}
