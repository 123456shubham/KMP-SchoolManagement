package org.example.schoolmanagement

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.interop.UIKitView
import androidx.compose.ui.unit.dp
import kotlinx.cinterop.*
import platform.AVFoundation.*
import platform.Foundation.NSError
import platform.CoreGraphics.CGRect
import platform.darwin.NSObject
import platform.QuartzCore.CATransaction
import platform.QuartzCore.kCATransactionDisableActions
import platform.UIKit.*
import platform.posix.memcpy
import platform.Foundation.NSProcessInfo

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun CameraView(onImageCaptured: (ByteArray) -> Unit) {
    // Detect Simulator (no camera available there)
    val isSimulator = remember {
        val model = NSProcessInfo.processInfo.environment["SIMULATOR_DEVICE_NAME"]
        model != null
    }

    if (isSimulator) {
        // Fallback view for Simulator
        Box(
            modifier = Modifier.fillMaxSize().background(Color.Gray),
            contentAlignment = Alignment.Center
        ) {
            Text("📱 Camera not available in Simulator", color = Color.White)
        }
        return
    }

    var session by remember { mutableStateOf<AVCaptureSession?>(null) }
    var output by remember { mutableStateOf<AVCapturePhotoOutput?>(null) }

    LaunchedEffect(Unit) {
        // Request permission
        AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) { granted ->
            if (!granted) {
                println("❌ Camera permission not granted")
                return@requestAccessForMediaType
            }

            val device = (AVCaptureDevice.devicesWithMediaType(AVMediaTypeVideo) as? List<*>) // all video devices
                ?.mapNotNull { it as? AVCaptureDevice }
                ?.firstOrNull { it.position == AVCaptureDevicePositionFront }
                ?: return@requestAccessForMediaType

            val input = AVCaptureDeviceInput.deviceInputWithDevice(device, error = null) as AVCaptureDeviceInput
            val photoOutput = AVCapturePhotoOutput().apply {
                setPreparedPhotoSettingsArray(
                    listOf(AVCapturePhotoSettings.photoSettingsWithFormat(mapOf(AVVideoCodecKey to AVVideoCodecJPEG))),
                    null
                )
            }

            val captureSession = AVCaptureSession().apply {
                sessionPreset = AVCaptureSessionPresetPhoto
                addInput(input)
                addOutput(photoOutput)
                startRunning()
            }

            session = captureSession
            output = photoOutput
        }
    }

    session?.let { activeSession ->
        val previewLayer = remember(activeSession) {
            AVCaptureVideoPreviewLayer(session = activeSession).apply {
                videoGravity = AVLayerVideoGravityResizeAspectFill
            }


    }

        Box(modifier = Modifier.fillMaxSize()) {
            // Camera preview
            UIKitView(
                modifier = Modifier.fillMaxSize(),
                background = Color.Black,
                factory = {
                    val container = UIView()
                    previewLayer.frame = container.bounds
                    container.layer?.addSublayer(previewLayer)
                    container
                },
                onResize = { _, rect: CValue<CGRect> ->
                    CATransaction.begin()
                    CATransaction.setValue(true, kCATransactionDisableActions)
                    previewLayer.frame = rect
                    CATransaction.commit()
                }
            )

            // Capture button
            Button(
                onClick = {
                    val settings = AVCapturePhotoSettings.photoSettingsWithFormat(
                        mapOf(AVVideoCodecKey to AVVideoCodecJPEG)
                    )
                    output?.capturePhotoWithSettings(settings, delegate = object : NSObject(), AVCapturePhotoCaptureDelegateProtocol {
                        override fun captureOutput(
                            output: AVCapturePhotoOutput,
                            didFinishProcessingPhoto: AVCapturePhoto,
                            error: NSError?
                        ) {
                            didFinishProcessingPhoto.fileDataRepresentation()?.let { nsData ->
                                val bytes = ByteArray(nsData.length.toInt())
                                bytes.usePinned { pinned ->
                                    memcpy(pinned.addressOf(0), nsData.bytes, nsData.length)
                                }
                                onImageCaptured(bytes)
                            }
                        }
                    })
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            ) {
                Text("📸 Capture")
            }
        }

        // Stop session when Composable is disposed
        DisposableEffect(activeSession) {
            onDispose {
                activeSession.stopRunning()
            }
        }
    }
}
