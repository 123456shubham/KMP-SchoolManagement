package org.example.schoolmanagement

import androidx.compose.ui.graphics.ImageBitmap

expect fun byteArrayToImageBitmap(bytes: ByteArray): ImageBitmap
