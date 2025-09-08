package org.example.schoolmanagement.model.admin

import androidx.compose.ui.graphics.Color
import org.example.schoolmanagement.constantVariable.FabPosition

data class FabConfiguration(
    val position: FabPosition = FabPosition.Center, // Where the FAB will be positioned
    val onClick: () -> Unit,                        // Action when the FAB is clicked
    val contentDescription: String? = null,         // Accessibility description (for TalkBack)
    val backgroundColor: Color = Color.Black,       // Background color of the FAB
//    val contentColor: Color = contentColorFor(backgroundColor) // Icon/text color based on background
)