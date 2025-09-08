package org.example.schoolmanagement.screen.admin.navigation

sealed class ScreenRoute(val route: String) {
    object Home : ScreenRoute("Home")
    object Post : ScreenRoute("Post")
    object Profile : ScreenRoute("Profile")
    object AddTeacher : ScreenRoute("AddTeacher")
    object AllTeacher : ScreenRoute("AllTeacher")
    object Logout : ScreenRoute("Logout")
}