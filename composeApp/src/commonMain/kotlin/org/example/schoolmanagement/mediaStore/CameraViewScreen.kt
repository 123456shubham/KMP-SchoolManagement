package org.example.schoolmanagement.mediaStore

import androidx.compose.runtime.*

import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.schoolmanagement.CameraView

class CameraViewScreen(
    val onImageCaptured: (ByteArray) -> Unit
) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        CameraView { bytes ->
            onImageCaptured(bytes)
            navigator.pop() // go back to AddTeacher
        }
    }
}


