package com.example.nutritiontracker.ui.navigation.ingredients

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nutritiontracker.domain.model.ingredients.FabItem

@Composable
fun IngredientExpandableFabMenu(
    onScanBarcode: () -> Unit,
    onManualLookup: () -> Unit,
    onManualEntry: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    val items = listOf(
        FabItem(
            label = "Scan Barcode",
            icon = Icons.Default.QrCodeScanner,
            onClick = onScanBarcode
        ),
        FabItem(
            label = "Manual Lookup",
            icon = Icons.Default.Search,
            onClick = onManualLookup
        ),
        FabItem(
            label = "Manual Entry",
            icon = Icons.Default.Edit,
            onClick = onManualEntry
        )
    )

    Column(
        horizontalAlignment = Alignment.End
    ) {

        AnimatedVisibility(visible = expanded) {
            Column(
                horizontalAlignment = Alignment.End
            ) {

                items.forEach { item ->
                    SmallFabItem(item) {
                        expanded = false
                        item.onClick()
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        FloatingActionButton(
            onClick = { expanded = !expanded }
        ) {
            Icon(
                imageVector = if (expanded) Icons.Default.Close else Icons.Default.Add,
                contentDescription = "Import/Add Ingredient"
            )
        }
    }
}