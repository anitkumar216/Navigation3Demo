package com.anitkumar.navigation3demo.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.scene.rememberSceneSetupNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.anitkumar.navigation3demo.ui.screens.DashboardScreenUi
import com.anitkumar.navigation3demo.ui.screens.WelcomeScreenUi

@ExperimentalMaterial3Api
@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@Composable
fun Navigation(
    modifier: Modifier = Modifier,
    backStack: MutableList<NavKey>
) {
    NavDisplay(
        modifier = Modifier,
        backStack = backStack,
        entryDecorators = listOf(
            rememberSavedStateNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
            rememberSceneSetupNavEntryDecorator()
        ),
        entryProvider = { key ->
            when (key) {
                is WelcomeScreen -> {
                    NavEntry(
                        key = key
                    ) {
                        WelcomeScreenUi(
                            modifier = modifier,
                            navigateToDashboardScreen = {
                                backStack.clear()
                                backStack.add(DashboardScreen(it))
                            }
                        )
                    }
                }


                is DashboardScreen -> {
                    NavEntry(
                        key = key
                    ) {
                        DashboardScreenUi(
                            modifier = Modifier,
                            data = key.data,
                            onLogout = {
                                backStack.clear()
                                backStack.add(WelcomeScreen)
                            }
                        )
                    }
                }

                else -> throw RuntimeException("Invalid NavKey.")
            }
        },
        transitionSpec = {
            slideInHorizontally(initialOffsetX = { it/3 }) + fadeIn() togetherWith
                    slideOutHorizontally(targetOffsetX = { -it/4 }) + fadeOut()
        },
        popTransitionSpec = {
            scaleIn(initialScale = 0.98f) + fadeIn() togetherWith
                    scaleOut(targetScale = 0.96f) + fadeOut()
        },
        predictivePopTransitionSpec = {
            slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
        }
    )
}