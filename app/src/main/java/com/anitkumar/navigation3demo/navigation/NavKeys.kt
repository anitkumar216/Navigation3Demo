package com.anitkumar.navigation3demo.navigation

import androidx.navigation3.runtime.NavKey
import com.anitkumar.navigation3demo.R
import kotlinx.serialization.Serializable

@Serializable
data object WelcomeScreen : NavKey
@Serializable
data class DashboardScreen(val data: String) : NavKey

@Serializable
data class HomeScreen(
    val refreshTrigger: Int = 0
) : NavKey, BottomNavItem {
    override val fillIcon: Int = R.drawable.baseline_home_24
    override val outlineIcon: Int = R.drawable.outline_home_24
    override val title: String = "Home"
}

@Serializable
data class ProfileScreen(
    val cityId: Int = 0
) : NavKey, BottomNavItem {
    override val fillIcon: Int = R.drawable.baseline_person_24
    override val outlineIcon: Int = R.drawable.outline_person_24
    override val title: String = "Profile"
}


interface BottomNavItem {
    val fillIcon: Int
    val outlineIcon: Int
    val title: String
}