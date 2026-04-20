package at.winter.safescribe.ui.screens.noteslist.components

import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import at.winter.safescribe.R
import at.winter.safescribe.ui.components.ScribeTextButtonPrimary

@Composable
fun AddNoteButton(onButtonClicked: () -> Unit){
    ExtendedFloatingActionButton(
        onClick = onButtonClicked,
        icon = { Icon(painter = painterResource(R.drawable.sharp_edit_24), contentDescription = "Add new Note") },
        text = { ScribeTextButtonPrimary("Scribe") }
    )
}

@Preview(showBackground = true)
@Composable
fun AddNoteButtonPreview(){
    AddNoteButton({})
}