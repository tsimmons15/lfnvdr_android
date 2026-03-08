package com.example.nutritiontracker.ui.screens

import androidx.camera.core.Camera
import com.example.nutritiontracker.ui.scanner.CameraPreview
import com.example.nutritiontracker.ui.scanner.ScannerOverlay

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.nutritiontracker.ui.scanner.FlashlightButton


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScannerScreen(
    onBarcodeScanned: (String) -> Unit,
    onClose: () -> Unit
) {
    var scanLocked by remember { mutableStateOf(false) }
    var camera: Camera? = null
    var lightOn: Boolean = false

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scan Ingredient") },
                navigationIcon = {
                    IconButton(onClick = onClose) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton =  {
            FloatingActionButton(
                onClick = {
                    //FlashlightButton(camera)

                    lightOn = !lightOn
                }
            ) {
                Icon(if (lightOn)
                    Icons.Filled.FlashlightOff
                    else Icons.Filled.FlashlightOn,
                    contentDescription = "Turn on Flashlight")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            CameraPreview(
                onBarcodeDetected = onBarcodeScanned
            )
            ScannerOverlay()
        }
    }
}