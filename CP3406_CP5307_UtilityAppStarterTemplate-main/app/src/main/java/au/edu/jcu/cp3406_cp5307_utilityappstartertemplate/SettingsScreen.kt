package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(viewModel: ConverterViewModel) {
    val theme by viewModel.theme.collectAsState()
    val precision by viewModel.precision.collectAsState()
    val historyEnabled by viewModel.historyEnabled.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)

        // Theme Setting
        Column {
            Text("Theme", style = MaterialTheme.typography.titleMedium)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Light", "Dark", "System").forEach { mode ->
                    FilterChip(
                        selected = theme == mode,
                        onClick = { viewModel.setTheme(mode) },
                        label = { Text(mode) }
                    )
                }
            }
        }

        // Decimal Precision
        Column {
            Text("Decimal Precision", style = MaterialTheme.typography.titleMedium)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(2, 4, 6).forEach { p ->
                    FilterChip(
                        selected = precision == p,
                        onClick = { viewModel.setPrecision(p) },
                        label = { Text("$p Digits") }
                    )
                }
            }
        }

        // History Toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Enable History", style = MaterialTheme.typography.titleMedium)
                Text("Save your conversions locally", style = MaterialTheme.typography.bodySmall)
            }
            Switch(
                checked = historyEnabled,
                onCheckedChange = { viewModel.setHistoryEnabled(it) }
            )
        }

        HorizontalDivider()

        // About Section
        Column {
            Text("About", style = MaterialTheme.typography.titleMedium)
            Text("Modern Unit Converter", style = MaterialTheme.typography.bodyLarge)
            Text("Version 1.0.0", style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(8.dp))
            Text("This app provides real-time conversions for Length, Weight, Temperature, Area, Volume, Time, Speed, and Data Storage.")
        }
    }
}
