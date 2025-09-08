package org.example.schoolmanagement

import androidx.compose.runtime.Composable

@Composable
expect fun CameraView(onImageCaptured: (ByteArray) -> Unit)
