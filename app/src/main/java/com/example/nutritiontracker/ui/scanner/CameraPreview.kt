package com.example.nutritiontracker.ui.scanner

import android.util.Log
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.currentStateAsState
import com.example.nutritiontracker.domain.model.scanner.BarcodeAnalyzer

@Composable
fun CameraPreview(
    onBarcodeDetected: (String) -> Unit
) {

    val lifecycleOwner = LocalLifecycleOwner.current

    Log.d("CameraLifecycle", lifecycleOwner.lifecycle.currentStateAsState().value.toString())
    Log.d("LifecycleOwner", lifecycleOwner::class.java.name)

    var camera: Camera? = null
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { ctx ->

            val previewView = PreviewView(ctx)

            val cameraProviderFuture =
                ProcessCameraProvider.getInstance(ctx)

            cameraProviderFuture.addListener({
                var cameraProvider: ProcessCameraProvider? = null
                try {
                    cameraProvider = cameraProviderFuture.get()
                    Log.d("CameraX", "Camera provider ready")
                } catch (e: Exception) {
                    Log.e("CameraX", "Camera provider failed", e)
                }

                val preview = Preview.Builder().build()
                preview.surfaceProvider = previewView.surfaceProvider

                val scanner = createBarcodeScanner()

                val analysis = ImageAnalysis.Builder()
                    .setBackpressureStrategy(
                        ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST
                    )
                    .build()

                analysis.setAnalyzer(
                    ContextCompat.getMainExecutor(ctx),
                    BarcodeAnalyzer(scanner, onBarcodeDetected)
                )

                val cameraSelector =
                    CameraSelector.Builder()
                        .requireLensFacing(
                            CameraSelector.LENS_FACING_BACK
                        )
                        .build()

                cameraProvider?.unbindAll()

                try {
                    camera = cameraProvider?.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview,
                        analysis
                    )
                    Log.d("CameraX", "Camera provider bind to lifecycle succeeded")
                }
                catch (e: Exception) {
                    Log.e("CameraX", "Camera provider bind to lifecycle failed", e)
                }

            }, ContextCompat.getMainExecutor(ctx))

            previewView
        }
    )
}