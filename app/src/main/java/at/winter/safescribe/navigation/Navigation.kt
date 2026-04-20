package at.winter.safescribe.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import at.winter.safescribe.ui.screens.login.LoginScreen
import at.winter.safescribe.ui.screens.notesdetail.NotesDetailScreen
import at.winter.safescribe.ui.screens.noteslist.NotesListScreen
import at.winter.safescribe.navigation.destinations.BaseDestinations
import at.winter.safescribe.navigation.destinations.LoginDestination
import at.winter.safescribe.navigation.destinations.NotesDestination
import at.winter.safescribe.presentation.login.VmLoginScreen
import at.winter.safescribe.presentation.notes.details.VmNotesDetailScreen
import at.winter.safescribe.presentation.notes.list.VmNotesListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Navigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = BaseDestinations.Login,
        modifier = Modifier
            .fillMaxSize()
    ) {
        navigation<BaseDestinations.Login>(startDestination = LoginDestination.Login) {
            composable<LoginDestination.Login>{
                val vmLoginScreen = it.sharedViewModel<VmLoginScreen>(navController)
                val loginState by vmLoginScreen.state.collectAsStateWithLifecycle()
                LoginScreen(
                    state = loginState,
                    onEvent = vmLoginScreen::onEvent,
                    onLoggedIn = {
                        navController.navigate(BaseDestinations.Notes) {
                            popUpTo(BaseDestinations.Login) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }

        navigation<BaseDestinations.Notes>(startDestination = NotesDestination.ListScreen) {
            composable<NotesDestination.ListScreen>{
                val vmNotesListScreen = hiltViewModel<VmNotesListScreen>()
                val state by vmNotesListScreen.state.collectAsStateWithLifecycle()
                NotesListScreen(
                    state = state,
                    onNoteSelected = { selectedNote -> navController.navigate(NotesDestination.DetailScreen(selectedNote)) },
                    onAddNoteClicked = { navController.navigate(NotesDestination.DetailScreen(null)) }
                )
            }
            composable<NotesDestination.DetailScreen>{
                val vmNotesDetailScreen = hiltViewModel<VmNotesDetailScreen>()
                val state by vmNotesDetailScreen.state.collectAsStateWithLifecycle()
                NotesDetailScreen(
                    state = state,
                    onEvent = vmNotesDetailScreen::onEvent,
                    navigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}


@Composable
inline fun <reified T : ViewModel> NavBackStackEntry.sharedViewModel(navController: NavController): T {
    val navGraphRoute = destination.parent?.route ?: return hiltViewModel()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return hiltViewModel(parentEntry)
}
