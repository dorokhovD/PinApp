package com.dorox.pinapp.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navHostController: NavHostController,
    postsScreenContent: @Composable () -> Unit,
    mapScreenContent: @Composable () -> Unit,
    chatScreenContent: @Composable () -> Unit,
    profileScreenContent: @Composable () -> Unit,
    createPostScreenContent: @Composable () -> Unit,
    authScreenContent: @Composable () -> Unit,
    userPostsScreenContent: @Composable () -> Unit,
    editPostScreenContent: @Composable () -> Unit
) {


    NavHost(
        modifier = modifier,
        navController = navHostController,
        startDestination = Screen.Posts.route
    ) {

        composable(
            route = Screen.Posts.route,
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            postsScreenContent()
        }

        composable(
            route = Screen.CreatePost.route,
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            createPostScreenContent()
        }

        composable(
            route = Screen.EditPost.route,
            arguments = listOf(navArgument("postId") {
                type = NavType.StringType
            }),
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            editPostScreenContent()
        }

        composable(
            route = Screen.Map.route,
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            mapScreenContent()
        }

        composable(
            route = Screen.Chats.route,
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            chatScreenContent()
        }

        composable(
            route = Screen.Profile.route,
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            profileScreenContent()
        }

        composable(
            route = Screen.Auth.route,
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            authScreenContent()
        }

        composable(
            route = Screen.UserPosts.route,
            enterTransition = { fadeIn(tween(200))  },
            exitTransition = { fadeOut(tween(200))  }
        ) {
            userPostsScreenContent()
        }
    }
}

// slideInHorizontally() slideOutHorizontally()
sealed class Screen(val route: String) {
    object Posts : Screen("posts")
    object CreatePost : Screen("create_post")
    object Map : Screen("map")
    object Chats : Screen("chats")
    object Profile : Screen("profile")
    object Auth : Screen("auth")
    object UserPosts : Screen("user_posts")
    object EditPost : Screen("edit_post/{postId}") {
        fun createRoute(postId: String) = "edit_post/$postId"
    }
}