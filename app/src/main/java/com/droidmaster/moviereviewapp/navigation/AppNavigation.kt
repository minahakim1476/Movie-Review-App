package com.droidmaster.moviereviewapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.droidmaster.moviereviewapp.features.auth.ui.LoginScreen
import com.droidmaster.moviereviewapp.features.auth.ui.SignUpScreen
import com.droidmaster.moviereviewapp.features.favourite.ui.FavouriteScreen
import com.droidmaster.moviereviewapp.features.home.HomeViewModel
import com.droidmaster.moviereviewapp.features.home.ui.HomeScreen
import com.droidmaster.moviereviewapp.features.moviedetails.MovieDetailsViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.ui.MovieDetailsScreen
import com.droidmaster.moviereviewapp.features.onboarding.OnBoardingScreen1
import com.droidmaster.moviereviewapp.features.onboarding.OnBoardingScreen2
import com.droidmaster.moviereviewapp.features.profile.ui.ProfileScreen
import com.droidmaster.moviereviewapp.features.search.ui.SearchScreen

@Composable
fun AppNavigation(
    homeViewModel: HomeViewModel,
    movieDetailsViewModel: MovieDetailsViewModel
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.HomeScreen
    ) {
        composable<Routes.onBoardingScreen1> {
            OnBoardingScreen1()
        }

        composable<Routes.onBoardingScreen2> {
            OnBoardingScreen2()
        }

        composable<Routes.LoginScreen> {
            LoginScreen()
        }

        composable<Routes.SignUpScreen> {
            SignUpScreen()
        }

        composable<Routes.HomeScreen> {
            HomeScreen(homeViewModel , navController)
        }

        composable<Routes.SearchScreen> {
            SearchScreen()
        }

        composable<Routes.FavouriteScreen> {
            FavouriteScreen()
        }

        composable<Routes.ProfileScreen> {
            ProfileScreen()
        }

        composable<Routes.MovieDetailsScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.MovieDetailsScreen>()
            MovieDetailsScreen(
                movieId = route.id,
                viewModel = movieDetailsViewModel,
                navController = navController
            )
        }
    }
}