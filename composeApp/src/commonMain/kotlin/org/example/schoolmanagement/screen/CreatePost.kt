package org.example.schoolmanagement.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import org.example.schoolmanagement.screen.CommonUI.AppButton
import org.example.schoolmanagement.screen.CommonUI.CommonTextView
import org.example.schoolmanagement.screen.CommonUI.MyOutlinedTextField
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.image
import schoolmanagement.composeapp.generated.resources.smile
import schoolmanagement.composeapp.generated.resources.video_camera

// Simple Media model
sealed class MediaItem(val uri: String) {
    class ImageItem(uri: String) : MediaItem(uri)
    class VideoItem(uri: String) : MediaItem(uri)
}

object CreatePost : Screen {
    @Composable
    override fun Content() {
        var description by rememberSaveable { mutableStateOf("") }
        var mediaList by rememberSaveable { mutableStateOf(listOf<MediaItem>()) }

        Box(modifier = Modifier.fillMaxSize().background(AppColor.White)) {

            Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                MyOutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = "Description",
                    maxLines = 5
                )

                // Show selected media preview
                if (mediaList.isNotEmpty()) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(mediaList) { media ->
                            when (media) {
                                is MediaItem.ImageItem -> {
                                    // Example placeholder image
                                    Image(
                                        painter = painterResource(Res.drawable.image),
                                        contentDescription = "Selected Image",
                                        modifier = Modifier.size(80.dp)
                                            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                    )
                                }
                                is MediaItem.VideoItem -> {
                                    // Show video icon as preview
                                    Image(
                                        painter = painterResource(Res.drawable.video_camera),
                                        contentDescription = "Selected Video",
                                        modifier = Modifier.size(80.dp)
                                            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, end = 10.dp)
                    .align(Alignment.BottomCenter)


            ) {
                Row(modifier = Modifier.fillMaxWidth().padding(10.dp).border(
                    width = 2.dp,
                    color = Color.Gray,
                    shape = RoundedCornerShape(8.dp)
                ), verticalAlignment = Alignment.CenterVertically) {
                    CommonTextView("Add to your post", color = Color.Black, paddingStart = 10.dp, paddingEnd = 10.dp)


                    IconButton(onClick = {
                        // TODO: open image picker and add to list
                        mediaList = mediaList + MediaItem.ImageItem("dummy_image_uri")
                    }) {
                        Image(painter = painterResource(Res.drawable.image), contentDescription = null)
                    }

                    IconButton(onClick = {
                        // TODO: open video picker and add to list
                        mediaList = mediaList + MediaItem.VideoItem("dummy_video_uri")
                    }) {
                        Image(painter = painterResource(Res.drawable.video_camera), contentDescription = null)
                    }

                    IconButton(onClick = { /* maybe add emoji */ }) {
                        Image(painter = painterResource(Res.drawable.smile), contentDescription = null)
                    }
                }
                AppButton("Save Post", modifier = Modifier.fillMaxWidth(), background = AppColor.Orange,paddingTop = 10.dp, paddingBottom = 10.dp, paddingStart = 10.dp, paddingEnd = 10.dp)
            }
        }
    }
}
