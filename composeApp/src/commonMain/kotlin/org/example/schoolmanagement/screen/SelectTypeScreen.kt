package org.example.schoolmanagement.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.schoolmanagement.model.TypeModel
import org.example.schoolmanagement.screen.CommonUI.AppButton
import org.example.schoolmanagement.screen.CommonUI.CommonTextView
import org.example.schoolmanagement.screen.LoginScreen
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.book
import schoolmanagement.composeapp.generated.resources.locationpin
import schoolmanagement.composeapp.generated.resources.security
import schoolmanagement.composeapp.generated.resources.user


object SelectTypeScreen : Screen {
    @Composable
    override fun Content() {
        val typeList=listOf(
            TypeModel(Res.drawable.security,"Manage school operation,teachers & Facility","Admin"),
            TypeModel(Res.drawable.book,"Manage classes ,student,and assignment","Teacher"),
            TypeModel(Res.drawable.user,"View progress ,homework and school updates","Parents/Student"),
            TypeModel(Res.drawable.user,"Manage fees and payments records","Fess Counter"),
            TypeModel(Res.drawable.locationpin,"Manage transport routes and student pickup","Bus Driver"),
        )
        Box(modifier = Modifier.fillMaxSize().background(AppColor.White).navigationBarsPadding().statusBarsPadding()){
            Column(modifier = Modifier.fillMaxWidth()) {
                CommonTextView("Welcome to EduManage", fontWeight = FontWeight.Bold, paddingStart = 10.dp, paddingTop = 10.dp, paddingEnd = 10.dp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2), // 👈 2 columns grid
                    modifier = Modifier.padding(8.dp)
                ) {
                    items(typeList.size) { type ->
                       TypeItem(typeList[type])
                    }
                }
            }
        }
    }

}


@Composable
fun TypeItem(typeModel: TypeModel){
    val navigator= LocalNavigator.currentOrThrow

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp)
            .padding(10.dp),
        shape = RoundedCornerShape(16.dp), // 👈 Corner radius
        colors = CardDefaults.cardColors( // 👈 Correct way
            containerColor = Color.White, // Background color of the card
            contentColor = Color.Black    // Default text/icon color inside
        ),
        elevation = CardDefaults.elevatedCardElevation(6.dp) // 👈 Elevation
    )
    {

        Column(modifier= Modifier.fillMaxWidth()) {
            Image(painter = painterResource(typeModel.img), contentDescription = null, modifier = Modifier.fillMaxWidth().align(Alignment.CenterHorizontally).padding(top = 20.dp).size(32.dp))
            CommonTextView(typeModel.name, textAlign = TextAlign.Center, fontSize = 16.sp, fontWeight = FontWeight.Bold, paddingTop = 20.dp, modifier = Modifier.fillMaxWidth())
            CommonTextView(typeModel.desc, textAlign = TextAlign.Center, fontSize = 12.sp, fontWeight = FontWeight.Normal, paddingTop = 10.dp, paddingBottom = 20.dp, paddingStart = 5.dp, paddingEnd = 5.dp)
            AppButton("Continue ",
                background = AppColor.Orange, paddingTop = 0.dp, paddingStart = 10.dp, paddingEnd = 10.dp, paddingBottom = 10.dp,
                textColor = AppColor.White, onClick = {navigator.push(LoginScreen(typeModel.name))})
        }
    }
}