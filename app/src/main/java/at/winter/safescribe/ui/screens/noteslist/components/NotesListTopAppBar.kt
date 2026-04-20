package at.winter.safescribe.ui.screens.noteslist.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import at.winter.safescribe.ui.components.ScribeTextHeadingMedium

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesListTopAppBar() {
    TopAppBar(
        colors = topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        ),
        title = {
            ScribeTextHeadingMedium("SaveScribe")
        }
    )
}