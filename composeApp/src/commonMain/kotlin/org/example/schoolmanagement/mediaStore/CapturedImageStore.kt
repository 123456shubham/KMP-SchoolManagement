package org.example.schoolmanagement.mediaStore

import kotlinx.coroutines.flow.MutableStateFlow

/** Simple shared in-memory store for latest captured image bytes. */
object CapturedImageStore {
    val imageBytes = MutableStateFlow<ByteArray?>(null)

    fun setImage(bytes: ByteArray) {
        imageBytes.value = bytes
    }

    fun clear() {
        imageBytes.value = null
    }
}