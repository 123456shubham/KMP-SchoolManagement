package org.example.schoolmanagement.screen.admin.navigation


import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import androidx.compose.foundation.layout.*
import cafe.adriel.voyager.core.screen.Screen
import org.example.schoolmanagement.model.admin.NavBarItem
import org.example.schoolmanagement.screen.CommonUI.CurvedBottomBar
import org.example.schoolmanagement.screen.CreatePost
import org.example.schoolmanagement.screen.admin.AdminHomePage
import org.example.schoolmanagement.screen.admin.ProfileScreen
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.add
import schoolmanagement.composeapp.generated.resources.tab_home
import schoolmanagement.composeapp.generated.resources.tab_profile
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.LocalNavigatorSaver
import cafe.adriel.voyager.navigator.currentOrThrow
import kotlinx.coroutines.launch
import org.example.schoolmanagement.screen.admin.AddTeacher
import org.example.schoolmanagement.screen.admin.StaffScreen
import org.example.schoolmanagement.screen.admin.StaffTabs
import org.example.schoolmanagement.theme.AppColor

import schoolmanagement.composeapp.generated.resources.app_logo
import schoolmanagement.composeapp.generated.resources.menu
import schoolmanagement.composeapp.generated.resources.user

object AppNavigation : Screen {
    @Composable
    override fun Content() {
        AdminDrawerWithBottomNav()
    }
}
@Composable
private fun IconWithWhiteBg(
    iconPainter: Painter,
    iconSize: Dp = 18.dp,
    bgSize: Dp = 28.dp,
    tint: Color = MaterialTheme.colorScheme.primary,
    shape: Shape = CircleShape,
    drawableBg: Painter? = null // pass painterResource(Res.drawable.bg_white_circle) if you added PNG
) {
    if (drawableBg != null) {
        Box(
            modifier = Modifier.size(bgSize),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = drawableBg,
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
            Icon(
                painter = iconPainter,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(iconSize)
            )
        }
    } else {
        Surface(
            modifier = Modifier.size(bgSize),
            color = Color.White,
            shape = shape,
            tonalElevation = 2.dp,
            shadowElevation = 2.dp
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(
                    painter = iconPainter,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}

/** Drawer header white card (logo + name + email). */
@Composable
private fun DrawerHeader(
    logoPainter: Painter? = null, // pass painterResource(Res.drawable.school_logo) if added
    title: String = "School Name",
    subtitle: String = "school@email.com"
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .height(IntrinsicSize.Min),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // White circular holder for logo/avatar
            Surface(
                modifier = Modifier.size(56.dp),
                color = Color.White,
                shape = CircleShape,
                tonalElevation = 2.dp,
                shadowElevation = 2.dp
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    if (logoPainter != null) {
                        Image(
                            painter = logoPainter,
                            contentDescription = "Logo",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                        )
                    } else {
                        Image(
                            painter = painterResource(Res.drawable.user),
                            contentDescription = "User",
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(0.8f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDrawerWithBottomNav() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // bottom nav state
    var selected by rememberSaveable { mutableStateOf(0) }

    // painters for your tab icons
    val homeIcon: Painter = painterResource(Res.drawable.tab_home)
    val postIcon: Painter = painterResource(Res.drawable.add)
    val profileIcon: Painter = painterResource(Res.drawable.tab_profile)

    // If you added a PNG background, uncomment:
    // val whiteBg: Painter = painterResource(Res.drawable.bg_white_circle)

    val items = listOf(
        NavBarItem("Home", "Home") { color ->
            IconWithWhiteBg(
                iconPainter = homeIcon,
                iconSize = 18.dp,
                bgSize = 28.dp,
                tint = color,
                // drawableBg = whiteBg // ← enable if using PNG drawable background
            )
        },
        NavBarItem("Post", "Post") { color ->
            IconWithWhiteBg(
                iconPainter = postIcon,
                iconSize = 18.dp,
                bgSize = 28.dp,
                tint = color,
                // drawableBg = whiteBg
            )
        },
        NavBarItem("Profile", "Profile") { color ->
            IconWithWhiteBg(
                iconPainter = profileIcon,
                iconSize = 18.dp,
                bgSize = 28.dp,
                tint = color,
                // drawableBg = whiteBg
            )
        },
    )

    // Drawer items with icons
    val drawerItems = listOf(
        "Home" to Res.drawable.tab_home,
        "Add Teachers" to Res.drawable.tab_profile,
        "All Staff" to Res.drawable.user,
        "Logout" to Res.drawable.app_logo
    )

    val navigator = LocalNavigator.currentOrThrow

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.8f) // 👈 drawer opens only half screen
                    .background(Color.White) // 👈 white background
            )
            {

                Spacer(Modifier.height(24.dp))

                DrawerHeader(
                    // If you added a logo PNG, uncomment:
                    // logoPainter = painterResource(Res.drawable.school_logo),
                    title = "My School",
                    subtitle = "contact@myschool.edu"
                )

                Spacer(Modifier.height(16.dp))
                Divider()

                drawerItems.forEach { (title, iconRes) ->
                    NavigationDrawerItem(
                        label = { Text(title) },
                        icon = {
                            Card( // 👈 White card background for icons
                                modifier = Modifier.size(36.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(2.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        painter = painterResource(iconRes),
                                        contentDescription = title,
                                        tint = Color.Unspecified, // keep original image colors
                                        modifier = Modifier.padding(6.dp)
                                    )
                                }
                            }
                        },
                        selected = false,
                        onClick = {
                            scope.launch { drawerState.close() }

                            when (title) {
                                "Home" -> selected = 0
                                "Add Teachers" -> navigator.push(AddTeacher)
                                "All Staff" -> navigator.push(StaffScreen)
//                                "All Teacher" -> selected = 2
                                "Logout" -> {
                                    // TODO: add your logout logic here
                                }
                            }
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                                colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color.Transparent, // light pink
                        unselectedContainerColor = Color.Transparent,
                        selectedIconColor = Color.Black,
                        unselectedIconColor = Color.Black,
                        selectedTextColor = Color.Black,
                        unselectedTextColor = Color.Black
                    )
                    )
                }

            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("School Management") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {

                            Image(
                                painter = painterResource(Res.drawable.menu),
                                contentDescription = "Menu"

                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White,
                        titleContentColor = Color.Black,
                        navigationIconContentColor = Color.Black
                    )

                )

            },

            bottomBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                ) {
                    CurvedBottomBar(
                        items = items,
                        selectedIndex = selected,
                        onItemSelected = { idx -> selected = idx },
                        fabRadius = 28.dp,
                        barHeight = 56.dp,
                        iconSize = 28.dp
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (items[selected].label) {
                    "Home" -> AdminHomePage.Content()
                    "Post" -> CreatePost.Content()
                    "Profile" -> ProfileScreen.Content()
                }
            }
        }
    }
}

