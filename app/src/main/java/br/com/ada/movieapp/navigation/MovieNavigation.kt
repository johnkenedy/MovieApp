package br.com.ada.movieapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.com.ada.movieapp.screens.details.DetailsScreen
import br.com.ada.movieapp.screens.home.HomeScreen

@Composable
fun MovieNavigation() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = MovieScreens.HomeScreen.name) {
        composable(route = MovieScreens.HomeScreen.name) {
            HomeScreen(navController = navController)
        }

        // build a route like this: root/detail-screen/id=34
        composable(
            route = MovieScreens.DetailsScreen.name + "/{movie}",
            arguments = listOf(navArgument(name = "movie") { type = NavType.StringType })
        ) {
            DetailsScreen(
                navController = navController,
                movieTitle = it.arguments?.getString("movie")
            )
        }
    }
}