package com.droidmaster.moviereviewapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.onBoardingScreen1
    ) {
        composable<Routes.onBoardingScreen1> {

        }

        composable<Routes.onBoardingScreen2> {

        }

        composable<Routes.LoginScreen> {

        }

        composable<Routes.SignUpScreen> {

        }

        composable<Routes.HomeScreen> {

        }

        composable<Routes.SearchScreen> {

        }

        composable<Routes.FavouriteScreen> {

        }

        composable<Routes.ProfileScreen> {

        }

        composable<Routes.MovieDetailsScreen> {

        }
    }
}