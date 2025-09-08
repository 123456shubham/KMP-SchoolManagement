package org.example.schoolmanagement.screen.admin

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.schoolmanagement.CameraView
import org.example.schoolmanagement.byteArrayToImageBitmap
import org.example.schoolmanagement.screen.CommonUI.*
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.camera_icon
import schoolmanagement.composeapp.generated.resources.profile_image

object AddTeacher : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        // Teacher form states
        var teacherName by rememberSaveable { mutableStateOf("") }
        var teacherMobile by rememberSaveable { mutableStateOf("") }
        var teacherEmail by rememberSaveable { mutableStateOf("") }
        var teacherAddress by rememberSaveable { mutableStateOf("") }
        var subjectName by rememberSaveable { mutableStateOf("") }
        var education by rememberSaveable { mutableStateOf("") }
        var experience by rememberSaveable { mutableStateOf("") }
        var salary by rememberSaveable { mutableStateOf("") }
        var selectedClasses by rememberSaveable { mutableStateOf(listOf<Int>()) }

        var profileImage by remember { mutableStateOf<ImageBitmap?>(null) }
        var showCamera by remember { mutableStateOf(false) }

        Scaffold(
            topBar = { AppToolbar("Add Teacher", onBackClick = { navigator.pop() }) }
        ) { paddingValues ->
            Box(modifier = Modifier.fillMaxSize().padding(paddingValues).background(AppColor.White)) {

                // --------- Form Content ----------
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    // Profile image with camera icon
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .background(AppColor.White)
                            .align(Alignment.CenterHorizontally)
                            .clickable { showCamera = true }
                    ) {
                        Card(
                            shape = CircleShape,
                            elevation = CardDefaults.cardElevation(3.dp),
                            colors = CardDefaults.cardColors(contentColor = AppColor.White),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            if (profileImage != null) {
                                Image(
                                    bitmap = profileImage!!,
                                    contentDescription = "Profile Image",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape) // clip image to circle
                                )
                            } else {
                                Image(
                                    painterResource(Res.drawable.profile_image),
                                    contentDescription = "Placeholder",
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        // Camera icon overlay at bottom center
                        Image(
                            painterResource(Res.drawable.camera_icon),
                            contentDescription = null,
                            modifier = Modifier
                                .size(24.dp)
                                .align(Alignment.BottomCenter)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Teacher fields
                    MyOutlinedTextField(
                        value = teacherName,
                        onValueChange = { teacherName = it },
                        placeholder = "Teacher Name",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )
                    MyOutlinedTextField(
                        value = teacherMobile,
                        onValueChange = { teacherMobile = it },
                        placeholder = "Teacher Mobile",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )
                    MyOutlinedTextField(
                        value = teacherEmail,
                        onValueChange = { teacherEmail = it },
                        placeholder = "Teacher Email",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )
                    MyOutlinedTextField(
                        value = teacherAddress,
                        onValueChange = { teacherAddress = it },
                        placeholder = "Teacher Address",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )
                    MyOutlinedTextField(
                        value = subjectName,
                        onValueChange = { subjectName = it },
                        placeholder = "Subject Name",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )
                    MyOutlinedTextField(
                        value = education,
                        onValueChange = { education = it },
                        placeholder = "Education",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )
                    MyOutlinedTextField(
                        value = experience,
                        onValueChange = { experience = it },
                        placeholder = "Experience",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )
                    MyOutlinedTextField(
                        value = salary,
                        onValueChange = { salary = it },
                        placeholder = "Salary",
                        paddingTop = 10.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )

                    // Allowed classes
                    CommonTextView(
                        "Allowed Classes",
                        paddingTop = 20.dp,
                        paddingStart = 10.dp,
                        paddingEnd = 10.dp
                    )

                    Column(modifier = Modifier.fillMaxSize()) {
                        ClassSelectionGrid(
                            selectedClasses = selectedClasses,
                            onSelectionChange = { newSelection ->
                                selectedClasses = newSelection
                            }
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        AppButton(
                            "Save Teacher",
                            textColor = AppColor.White,
                            background = AppColor.Orange,
                            paddingStart = 10.dp,
                            paddingEnd = 10.dp,
                            onClick = {
                                println("Selected classes: $selectedClasses")
                            }
                        )
                    }
                }

                // --------- Camera Overlay Full Screen ----------
                if (showCamera) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black)
                    ) {
                        CameraView { bytes ->
                            profileImage = byteArrayToImageBitmap(bytes)
                            showCamera = false
                        }

                        // Close button
                        FloatingActionButton(
                            onClick = { showCamera = false },
                            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
                        ) {
                            Text("X")
                        }
                    }
                }
            }
        }
    }
}
