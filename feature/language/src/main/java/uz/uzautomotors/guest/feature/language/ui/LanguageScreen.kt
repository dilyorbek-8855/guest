package uz.uzautomotors.guest.feature.language.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class AppLang { UZ, EN, RU }

@Composable
fun LanguageRoute(onContinue: () -> Unit) {
    var selected by remember { mutableStateOf(AppLang.EN) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(Modifier.height(32.dp))
        Text("Select Application Language", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        LangOption(title = "Uzbek", selected = selected == AppLang.UZ) { selected = AppLang.UZ }
        Spacer(Modifier.height(10.dp))
        LangOption(title = "English", selected = selected == AppLang.EN) { selected = AppLang.EN }
        Spacer(Modifier.height(10.dp))
        LangOption(title = "Russian", selected = selected == AppLang.RU) { selected = AppLang.RU }

        Spacer(Modifier.height(18.dp))

        Button(
            onClick = onContinue,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) { Text("Continue") }
    }
}

@Composable
private fun LangOption(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            RadioButton(selected = selected, onClick = onClick)
        }
    }
}
