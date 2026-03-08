package com.example.nutritiontracker.ui.scanner

import androidx.camera.core.Camera
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun FlashlightButton(
    camera: Camera?
) {

    var enabled by remember { mutableStateOf(false) }

    IconButton(
        onClick = {

            enabled = !enabled
            camera?.cameraControl?.enableTorch(enabled)

        }
    ) {

        Icon(
            imageVector =
                if (enabled) Icons.Default.FlashOn
                else Icons.Default.FlashOff,
            contentDescription = "Flashlight"
        )

    }
}