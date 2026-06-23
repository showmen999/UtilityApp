package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConverterScreen(viewModel: ConverterViewModel) {
    val inputValue by viewModel.inputValue.collectAsState()
    val category by viewModel.selectedCategory.collectAsState()
    val fromUnit by viewModel.fromUnit.collectAsState()
    val toUnit by viewModel.toUnit.collectAsState()
    val result by viewModel.result.collectAsState()
    val currencyUnits by viewModel.currencyUnits.collectAsState()
    
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Unit Converter", style = MaterialTheme.typography.headlineMedium)

        // Category Dropdown
        UnitDropdown(
            label = "Category",
            selectedUnit = category.displayName,
            units = Category.values().map { it.displayName },
            onUnitSelected = { name -> 
                Category.values().find { it.displayName == name }?.let { viewModel.onCategoryChange(it) }
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Input Value
        OutlinedTextField(
            value = inputValue,
            onValueChange = { viewModel.onInputChange(it) },
            label = { Text("Enter Value") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            trailingIcon = {
                if (inputValue.isNotEmpty()) {
                    IconButton(onClick = { viewModel.clear() }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear")
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        // From/To Units and Swap
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            UnitDropdown(
                label = "From",
                selectedUnit = fromUnit,
                units = ConverterLogic.getUnits(category, currencyUnits),
                onUnitSelected = { viewModel.onFromUnitChange(it) },
                modifier = Modifier.weight(1f)
            )

            IconButton(onClick = { viewModel.swapUnits() }) {
                Icon(Icons.Default.Refresh, contentDescription = "Swap")
            }

            UnitDropdown(
                label = "To",
                selectedUnit = toUnit,
                units = ConverterLogic.getUnits(category, currencyUnits),
                onUnitSelected = { viewModel.onToUnitChange(it) },
                modifier = Modifier.weight(1f)
            )
        }

        // Result Card
        if (result.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Result", style = MaterialTheme.typography.labelLarge)
                    Text(
                        text = "$result $toUnit",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(onClick = {
                            viewModel.saveToHistory()
                            Toast.makeText(context, "Saved to history", Toast.LENGTH_SHORT).show()
                        }) {
                            Text("Save History")
                        }
                        Spacer(Modifier.width(8.dp))
                        IconButton(onClick = {
                            clipboardManager.setText(AnnotatedString(result))
                            Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
                        }) {
                            Icon(Icons.Default.Done, contentDescription = "Copy")
                        }
                    }
                }
            }
        }
    }
}
