package uz.uzautomotors.guest.feature.auth.ui

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import uz.uzautomotors.guest.feature.auth.vm.AuthViewModel

@Composable
fun AuthRoute(
    onContinue: () -> Unit,
    vm: AuthViewModel = hiltViewModel()
) {
    AuthScreen(
        vm = vm,
        onContinue = { vm.submit(onContinue) }
    )
}
