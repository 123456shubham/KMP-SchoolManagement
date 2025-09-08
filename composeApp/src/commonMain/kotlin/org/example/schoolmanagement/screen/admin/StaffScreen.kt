package org.example.schoolmanagement.screen.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.schoolmanagement.screen.CommonUI.AppToolbar

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import org.example.schoolmanagement.theme.AppColor


object StaffScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        Scaffold(
            topBar = {
                AppToolbar(
                    title = "Staff List",
                    onBackClick = { navigator.pop() }
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .background(AppColor.White)
                    .fillMaxSize()
                    .padding(paddingValues)
                    .navigationBarsPadding()
            ) {
                StaffTabs()
            }
        }
    }
}

@Composable
fun StaffTabs() {
    var selectedTabIndex by rememberSaveable { mutableStateOf(0) }
    val tabs = listOf("Teacher", "Transport", "Other")

    // Tabs row
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 10.dp, end = 10.dp, top = 10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            tabs.forEachIndexed { index, title ->
                if (selectedTabIndex == index) {
                    // ✅ Selected tab
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF2196F3)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        onClick = { selectedTabIndex = index }
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = title, color = Color.White)
                        }
                    }
                } else {
                    // ❌ Unselected tab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(12.dp)
                            .clickable { selectedTabIndex = index },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = title, color = Color.Black)
                    }
                }
            }
        }
    }

    // Tab content
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 50.dp, start = 10.dp, end = 10.dp)
    ) {
        when (selectedTabIndex) {
            0 -> StaffTabLayout("teacher").Content()
            1 -> StaffTabLayout("transport").Content()
            2 -> StaffTabLayout("other").Content()
        }
    }
}
