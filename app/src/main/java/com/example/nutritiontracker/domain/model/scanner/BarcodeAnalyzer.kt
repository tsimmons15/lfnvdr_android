package com.example.nutritiontracker.domain.model.scanner

import android.util.Log
import androidx.annotation.OptIn
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.barcode.BarcodeScanner
import com.google.mlkit.vision.common.InputImage

class BarcodeAnalyzer(
    private val scanner: BarcodeScanner,
    private val onBarcodeDetected: (String) -> Unit
) : ImageAnalysis.Analyzer {

    private var lastAnalyzedTime = 0L
    private val analysisIntervalMs = 1000L // ~5 FPS

    @OptIn(ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val now = System.currentTimeMillis()

        if (now - lastAnalyzedTime < analysisIntervalMs) {
            imageProxy.close()
            return
        }

        lastAnalyzedTime = now

        val mediaImage = imageProxy.image
        if (mediaImage == null) {
            imageProxy.close()
            return
        }

        val image = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )
        Log.d("SCANNER_DEBUG", "Image being processed? $mediaImage")
        scanner.process(image)
            .addOnSuccessListener { barcodes ->

                for (barcode in barcodes) {
                    Log.d("SCANNER_DEBUG", "Found barcode: $barcode")
                    val value = barcode.rawValue
                    Log.d("SCANNER_DEBUG", "Barcode processed value: $value")
                    if (value != null) {
                        Log.d("SCANNER_DEBUG", "Sending barcode value to onBarcodeDetected")
                        onBarcodeDetected(value)
                    }

                }

            }
            .addOnCompleteListener {
                imageProxy.close()
            }
    }
}