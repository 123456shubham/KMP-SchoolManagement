package org.example.schoolmanagement.screen.admin

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.schoolmanagement.screen.CommonUI.AppButton
import org.example.schoolmanagement.screen.CommonUI.CommonTextView
import org.example.schoolmanagement.screen.CommonUI.MyOutlinedTextField
import org.example.schoolmanagement.screen.admin.navigation.AppNavigation
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.app_logo

object RegisterSchool : Screen {
    @Composable
    override fun Content() {
        Register()
    }
}

@Composable
fun Register(){
    val navigator= LocalNavigator.currentOrThrow
    var schoolName by rememberSaveable { mutableStateOf("") }
    var schoolMobileNumber by rememberSaveable { mutableStateOf("") }
    var schoolAddress by rememberSaveable { mutableStateOf("") }
    var schoolEmail by rememberSaveable { mutableStateOf("") }
    Box(modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()){
        Column(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 10.dp)) {
            Image(painter=painterResource(Res.drawable.app_logo),contentDescription = null, modifier = Modifier.align(Alignment.CenterHorizontally))
            CommonTextView(text = "Register School", modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 10.dp))
            MyOutlinedTextField(value = schoolName, onValueChange = { schoolName = it }, placeholder = "Enter School  Name", paddingTop = 30.dp, paddingStart = 10.dp, paddingEnd = 10.dp)
            MyOutlinedTextField(value = schoolMobileNumber, onValueChange = { schoolMobileNumber = it }, placeholder = "Enter School Mobile Number", paddingTop = 10.dp, paddingStart = 10.dp, paddingEnd = 10.dp)
            MyOutlinedTextField(value = schoolEmail, onValueChange = { schoolEmail = it }, placeholder = "Enter School E-Mail", paddingTop = 20.dp, paddingStart = 10.dp, paddingEnd = 10.dp)
            MyOutlinedTextField(value = schoolAddress, onValueChange = { schoolEmail = it }, placeholder = "Enter School Address", paddingTop = 20.dp, paddingStart = 10.dp, paddingEnd = 10.dp)
            AppButton("Register", paddingTop = 30.dp, paddingStart = 10.dp, paddingEnd = 10.dp, background = AppColor.Orange, onClick = {navigator.push(
                AppNavigation
            )})
        }
    }
}