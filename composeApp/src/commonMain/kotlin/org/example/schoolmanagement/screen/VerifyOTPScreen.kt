package org.example.schoolmanagement.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.schoolmanagement.screen.CommonUI.AppButton
import org.example.schoolmanagement.screen.CommonUI.CommonTextView
import org.example.schoolmanagement.screen.CommonUI.OtpView
import org.example.schoolmanagement.screen.admin.AdminHomePage
import org.example.schoolmanagement.screen.admin.RegisterSchool
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.app_logo


data class VerifyOTPScreen(val mobileNumber: String) : Screen{
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        var otp by rememberSaveable { mutableStateOf("") }
        Box(modifier = Modifier.fillMaxSize().background(AppColor.White)){

            Box(modifier = Modifier.fillMaxSize().background(AppColor.White)){
                Column(modifier = Modifier.fillMaxWidth().padding(start = 10.dp, end = 10.dp, top = 10.dp).align(Alignment.Center)) {
                    Image(painter = painterResource(Res.drawable.app_logo),contentDescription = null, modifier = Modifier.fillMaxWidth().align(
                        Alignment.CenterHorizontally))
                    CommonTextView("Verify OTP", textAlign = TextAlign.Center, fontSize = 24.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 30.dp))

                    OtpView(
                        modifier = Modifier
                            .padding(20.dp)
                            .align(Alignment.CenterHorizontally),
                        otpText = otp,
                        charColor = Color.Black,
                        charBackground = Color.Transparent,
                        charSize = 20.sp,
                        otpCount = 4,
                        onOtpTextChange = { otp = it }
                    )
                    AppButton("Verify OTP", paddingTop = 20.dp, textColor = AppColor.White, background = AppColor.Orange, paddingStart = 10.dp, paddingEnd = 10.dp, onClick = {navigator.push(
                        RegisterSchool)})
                }
            }
        }
    }
}