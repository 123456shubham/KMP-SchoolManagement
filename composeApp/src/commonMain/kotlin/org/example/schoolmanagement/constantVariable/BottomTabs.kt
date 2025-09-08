package org.example.schoolmanagement.constantVariable

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.add
import schoolmanagement.composeapp.generated.resources.tab_home

import schoolmanagement.composeapp.generated.resources.tab_profile


enum class BottomTabs(
    val label: String,
    val icon: @Composable () -> Unit
) {
    Home("Home", { Image(painterResource(Res.drawable.tab_home), contentDescription = null) }),
    Post("Post", { Image(painterResource(Res.drawable.add), contentDescription = null) }),
//    Offer("Offer", { Image(painterResource(Res.drawable.tab_offer), contentDescription = null) }),
    Profile("Profile", { Image(painterResource(Res.drawable.tab_profile), contentDescription = null) })

}