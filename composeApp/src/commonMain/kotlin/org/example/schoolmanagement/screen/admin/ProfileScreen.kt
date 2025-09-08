package org.example.schoolmanagement.screen.admin

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import org.example.schoolmanagement.screen.CommonUI.CommonTextView
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.baseline_edit_24
import schoolmanagement.composeapp.generated.resources.camera_icon
import schoolmanagement.composeapp.generated.resources.profile_image


object  ProfileScreen:Screen{
    @Composable
    override fun Content() {
        Box(modifier = Modifier.fillMaxSize().background(color = AppColor.White).statusBarsPadding()){
            Column {
                Box(modifier = Modifier.align(Alignment.CenterHorizontally).clip(CircleShape)){
                    Image(painterResource(Res.drawable.profile_image),contentDescription = null, modifier = Modifier.size(100.dp))
                    Image(painterResource(Res.drawable.camera_icon),contentDescription = null, modifier = Modifier.size(20.dp).align(Alignment.BottomCenter))
                }

                Row(modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 10.dp)) {
                    Image(painterResource(Res.drawable.baseline_edit_24),contentDescription = null, modifier = Modifier.size(20.dp))
                    CommonTextView("Edit Profile", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AppColor.primaryTextColor, modifier = Modifier.padding(start = 5.dp))
                }

                Card(modifier = Modifier
                    .fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 30.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(6.dp),) {

                    Column(modifier = Modifier.padding(vertical = 10.dp, horizontal = 10.dp)) {
                        CommonTextView("Name", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColor.placeholderBorderColour)
                        CommonTextView("Shubham Chauhan", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AppColor.primaryTextColor, modifier = Modifier.padding(top = 5.dp))
                    }

                }

                Card(modifier = Modifier
                    .fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 20.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(6.dp),) {

                    Column(modifier = Modifier.padding(vertical = 10.dp, horizontal = 10.dp)) {
                        CommonTextView("Phone", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColor.placeholderBorderColour)
                        CommonTextView("8571056426", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AppColor.primaryTextColor, modifier = Modifier.padding(top = 5.dp))
                    }

                }

                Card(modifier = Modifier
                    .fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 20.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(6.dp),) {

                    Column(modifier = Modifier.padding(vertical = 10.dp, horizontal = 10.dp)) {
                        CommonTextView("Email", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColor.placeholderBorderColour)
                        CommonTextView("shubham@gmail.com", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AppColor.primaryTextColor, modifier = Modifier.padding(top = 5.dp))
                    }

                }

                Card(modifier = Modifier
                    .fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 20.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(6.dp),) {

                    Column(modifier = Modifier.padding(vertical = 10.dp, horizontal = 10.dp)) {
                        CommonTextView("Address", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColor.placeholderBorderColour)
                        CommonTextView("Delhi : 110036", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = AppColor.primaryTextColor, modifier = Modifier.padding(top = 5.dp))
                    }

                }
            }

        }
    }

}