package uz.uzautomotors.guest.feature.auth.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import uz.uzautomotors.guest.feature.auth.vm.AuthViewModel

@Composable
fun AuthScreen(
    vm: AuthViewModel,
    onContinue: () -> Unit
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(32.dp))
        Text("Hi, Welcome Back! 👋", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text("Lorem ipsum dolor sit amet", style = MaterialTheme.typography.bodyMedium)

        Spacer(Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Spacer(Modifier.height(8.dp))

                Text("Enter Personal ID or Passport Number", style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = state.input,
                    onValueChange = vm::onInputChanged,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Passport Number or ID...") },
                    singleLine = true,
                    isError = state.input.isNotBlank() && !state.isValid,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii)
                )

                if (state.input.isNotBlank() && !state.isValid) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Format: Passport AB1234567 yoki JSHSHIR 14 ta raqam",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(Modifier.height(18.dp))

                Button(
                    onClick = onContinue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    enabled = state.isValid,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Continue")
                }
            }
        }
    }
}
