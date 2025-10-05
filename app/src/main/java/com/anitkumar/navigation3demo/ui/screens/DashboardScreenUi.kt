package com.anitkumar.navigation3demo.ui.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.scene.rememberSceneSetupNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.anitkumar.navigation3demo.navigation.HomeScreen
import com.anitkumar.navigation3demo.navigation.ProfileScreen
import com.anitkumar.navigation3demo.navigation.TopLevelBackStack

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@ExperimentalMaterial3Api
@Composable
fun DashboardScreenUi(
    modifier: Modifier = Modifier,
    data: String,
    onLogout: () -> Unit,
) {
    val bottomNavItems = remember {
        listOf(HomeScreen(), ProfileScreen())
    }
    val topLevelBackStack = remember { TopLevelBackStack<NavKey>(HomeScreen()) }
    var scrollToTop by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                bottomNavItems.forEach { item ->
                    val selected = when (item) {
                        is ProfileScreen -> topLevelBackStack.topLevelKey is ProfileScreen
                        else -> topLevelBackStack.topLevelKey == item
                    }
                    val isHomeSelected = selected && bottomNavItems.firstOrNull() == item

                    val hapticFeedback = LocalHapticFeedback.current

                    NavigationBarItem(
                        modifier = Modifier
                            .background(color = Color.White),
                        selected = selected,
                        onClick = {
                            hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                            if (isHomeSelected) {
                                // Re-selecting Home: scroll to top and pop to root of Home stack
                                scrollToTop = true
                                topLevelBackStack.replaceStack(bottomNavItems.first())
                            } else if (selected) {
                                // Re-selecting the same tab: pop to that tab's root screen
                                topLevelBackStack.replaceStack(item)
                            } else {
                                topLevelBackStack.switchTopLevel(item)
                            }
                        },
                        icon = {
                            Icon(
                                painter = if (selected)
                                    painterResource(item.fillIcon)
                                else
                                    painterResource(item.outlineIcon),
                                contentDescription = item.title,
                                tint = Color.Black,
                                modifier = Modifier
                                    .size(24.dp)
                            )
                        },
                        label = {
                            Text(
                                text = item.title,
                                color = Color.Black,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Transparent,
                            selectedTextColor = Color.Transparent,
                            indicatorColor = Color.Transparent,
                            unselectedIconColor = Color.Transparent,
                            unselectedTextColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        val screenModifier = modifier
            .fillMaxSize()
            .padding(innerPadding)

        val backStack = topLevelBackStack

        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White),
            backStack = backStack.backStack,
            onBack = { topLevelBackStack.removeLast() },
            entryDecorators = listOf(
                rememberSavedStateNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator(),
                rememberSceneSetupNavEntryDecorator()
            ),
            entryProvider = { key ->
                when (key) {
                    is HomeScreen -> {
                        NavEntry(
                            key = key
                        ) {
                            HomeScreenUi(
                                modifier = screenModifier,
                                data = data,
                                scrollToTop = scrollToTop
                            )
                        }
                    }

                    is ProfileScreen -> {
                        NavEntry(
                            key = key
                        ) {
                            ProfileScreenUi(
                                modifier = screenModifier,
                                onLogout = onLogout
                            )
                        }
                    }

                    else -> throw kotlin.RuntimeException("Invalid NavKey.")
                }
            },
            transitionSpec = {
                slideInHorizontally(initialOffsetX = { it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { -it })
            },
            popTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { it })
            },
            predictivePopTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { it })
            }
        )
    }
}

