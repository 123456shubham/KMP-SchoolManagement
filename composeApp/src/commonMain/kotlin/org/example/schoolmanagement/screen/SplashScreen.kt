package org.example.schoolmanagement.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import kotlinx.coroutines.delay
import org.example.schoolmanagement.theme.AppColor
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.app_logo

object SplashScreen : Screen{
    @Composable
    override fun Content() {

        val navigator = LocalNavigator.currentOrThrow

        // navigation after delay
        LaunchedEffect(Unit) {
            delay(3000)
            navigator.replace(SelectTypeScreen) // 👈 Navigate to your next screen (e.g., LoginScreen)
        }

        Box(modifier = Modifier.fillMaxSize().background(AppColor.White)){
            Image(painterResource(Res.drawable.app_logo),contentDescription = null, modifier = Modifier.align(Alignment.Center))
        }
    }

}