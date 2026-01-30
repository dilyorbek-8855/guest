package uz.uzautomotors.guest.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import uz.uzautomotors.guest.feature.auth.ui.AuthRoute
import uz.uzautomotors.guest.feature.language.ui.LanguageRoute

object Routes {
    const val AUTH = "auth"
    const val LANGUAGE = "language"
}

@Composable
fun GuestNavHost() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Routes.AUTH) {
        composable(Routes.AUTH) {
            AuthRoute(
                onContinue = { nav.navigate(Routes.LANGUAGE) }
            )
        }
        composable(Routes.LANGUAGE) {
            LanguageRoute(
                onContinue = { /* next screen */ }
            )
        }
    }
}
