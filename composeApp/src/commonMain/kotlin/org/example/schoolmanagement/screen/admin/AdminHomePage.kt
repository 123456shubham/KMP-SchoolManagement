package org.example.schoolmanagement.screen.admin

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import org.example.schoolmanagement.model.PostModel
import org.example.schoolmanagement.screen.CommonUI.CommonTextView
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.res_1
import schoolmanagement.composeapp.generated.resources.res_2
import schoolmanagement.composeapp.generated.resources.res_3
import schoolmanagement.composeapp.generated.resources.user

object AdminHomePage : Screen {
    @Composable
    override fun Content() {
        admin()

    }
}
@Composable
fun admin(){
    val list=listOf(
        PostModel(Res.drawable.res_1,"Shubham Chauhan","Maths Assignment For class 10th ",".2 hour ago"),
        PostModel(Res.drawable.res_2,"Prince Chauhan","Science Assignment For class 10th ",".2 hour ago"),
        PostModel(Res.drawable.res_3,"Anjali Chauhan","English Assignment For class 10th ",".2 hour ago"),

        )

    Box(modifier = Modifier.fillMaxSize().background(AppColor.White)){
        Column(modifier = Modifier.fillMaxSize()) {
            LazyColumn {
                items (list.size){item->
                    adminShowPost(list[item])

                }

            }
        }
    }
}

@Composable
fun adminShowPost(postModel: PostModel){
    Card(
        modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 10.dp),
        shape = RoundedCornerShape(16.dp), // 👈 Corner radius
        colors = CardDefaults.cardColors( // 👈 Correct way
            containerColor = Color.White, // Background color of the card
            contentColor = Color.Black    // Default text/icon color inside
        ),
        elevation = CardDefaults.elevatedCardElevation(6.dp) // 👈 Elevation
    ) {
        Column (modifier = Modifier.fillMaxWidth()){
            Row (modifier = Modifier.fillMaxWidth()){
                Image(painter = painterResource( Res.drawable.user),contentDescription = null, modifier = Modifier.size(48.dp).padding(top = 10.dp, start = 10.dp, end = 10.dp))
                Column(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp)) {
                    CommonTextView(postModel.name, paddingTop = 10.dp, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AppColor.primaryTextColor)
                    CommonTextView("${postModel.subject} ", paddingTop = 5.dp, fontWeight = FontWeight.Normal, fontSize = 14.sp, color = AppColor.primaryTextColor)
                    CommonTextView("${postModel.time} ", paddingTop = 5.dp, fontWeight = FontWeight.Normal, fontSize = 12.sp, color = AppColor.primaryTextColor)
                }
            }
            Image(painterResource(postModel.img),contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxWidth().padding(top = 10.dp))
        }

    }
}