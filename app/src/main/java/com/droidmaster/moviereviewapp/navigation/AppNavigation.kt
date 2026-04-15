package com.droidmaster.moviereviewapp.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.droidmaster.moviereviewapp.features.auth.AuthViewModel
import com.droidmaster.moviereviewapp.features.auth.ui.LoginScreen
import com.droidmaster.moviereviewapp.features.auth.ui.SignUpScreen
import com.droidmaster.moviereviewapp.features.genre.GenreMoviesViewModel
import com.droidmaster.moviereviewapp.features.genre.ui.GenreMoviesScreen
import com.droidmaster.moviereviewapp.features.home.HomeViewModel
import com.droidmaster.moviereviewapp.features.home.ui.HomeScreen
import com.droidmaster.moviereviewapp.features.moviedetails.MovieDetailsViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.ReviewsViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.ui.MovieDetailsScreen
import com.droidmaster.moviereviewapp.features.moviedetails.ui.components.DisplayImages
import com.droidmaster.moviereviewapp.features.moviedetails.ui.components.ReviewsScreen
import com.droidmaster.moviereviewapp.features.moviedetails.ui.components.WriteReviewScreen
import com.droidmaster.moviereviewapp.features.onboarding.OnBoardingScreen1
import com.droidmaster.moviereviewapp.features.onboarding.OnBoardingScreen2
import com.droidmaster.moviereviewapp.features.profile.ProfileViewModel
import com.droidmaster.moviereviewapp.features.profile.ui.EditProfileScreen
import com.droidmaster.moviereviewapp.features.profile.ui.ProfileScreen
import com.droidmaster.moviereviewapp.features.search.SearchViewModel
import com.droidmaster.moviereviewapp.features.search.ui.SearchScreen
import com.droidmaster.moviereviewapp.features.seemore.SeeMoreViewModel
import com.droidmaster.moviereviewapp.features.seemore.ui.SeeMoreScreen
import com.droidmaster.moviereviewapp.features.splashscreen.SplashScreen
import com.droidmaster.moviereviewapp.features.splashscreen.SplashViewModel
import com.droidmaster.moviereviewapp.features.watchlist.WatchlistViewModel
import com.droidmaster.moviereviewapp.features.watchlist.ui.FavouriteScreen

@Composable
fun AppNavigation(
    homeViewModel: HomeViewModel,
    movieDetailsViewModel: MovieDetailsViewModel,
    authViewModel: AuthViewModel,
    profileViewModel: ProfileViewModel,
    splashViewModel: SplashViewModel,
    watchlistViewModel: WatchlistViewModel
) {
    val navController = rememberNavController()
    val isOnboardingCompleted by splashViewModel.isOnboardingCompleted.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.SplashScreen,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(300)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it },
                animationSpec = tween(300)
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(300)
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(300)
            )
        }
    ) {
        composable<Routes.SplashScreen> {
            SplashScreen(
                onNavigateToNext = {
                    if (isOnboardingCompleted == null) return@SplashScreen

                    if (isOnboardingCompleted == true) {
                        navController.navigate(Routes.HomeScreen) {
                            popUpTo(Routes.SplashScreen) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Routes.onBoardingScreen1) {
                            popUpTo(Routes.SplashScreen) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable<Routes.onBoardingScreen1>(
            enterTransition = { fadeIn(tween(400)) },
            exitTransition = { fadeOut(tween(300)) }
        ) {
            OnBoardingScreen1(navController = navController)
        }

        composable<Routes.onBoardingScreen2>(
            enterTransition = {
                fadeIn(tween(400)) + slideInHorizontally(
                    initialOffsetX = { it / 4 },
                    animationSpec = tween(400)
                )
            },
            exitTransition = { fadeOut(tween(300)) }
        ) {
            OnBoardingScreen2(navController = navController)
        }

        composable<Routes.LoginScreen> {
            LoginScreen(
                viewModel = authViewModel,
                onSuccess = { navController.popBackStack() },
                onSignUp = { navController.navigate(Routes.SignUpScreen) }
            )
        }

        composable<Routes.SignUpScreen> {
            SignUpScreen(
                viewModel = authViewModel,
                onSuccess = {
                    navController.popBackStack()
                    navController.popBackStack()
                },
                onSignIn = {
                    navController.navigate(Routes.LoginScreen) {
                        popUpTo(Routes.SignUpScreen) { inclusive = true }
                    }
                }
            )
        }

        composable<Routes.HomeScreen>(
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            HomeScreen(homeViewModel, navController, authViewModel)
        }

        composable<Routes.SearchScreen>(
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            val searchViewModel: SearchViewModel = viewModel()
            SearchScreen(searchViewModel, navController)
        }

        composable<Routes.FavouriteScreen>(
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            FavouriteScreen(navController, watchlistViewModel, authViewModel)
        }

        composable<Routes.ProfileScreen>(
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            ProfileScreen(
                viewModel = profileViewModel,
                authViewModel = authViewModel,
                navController = navController
            )
        }

        composable<Routes.EditProfileScreen> {
            EditProfileScreen(
                viewModel = profileViewModel,
                navController = navController
            )
        }

        composable<Routes.MovieDetailsScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.MovieDetailsScreen>()
            MovieDetailsScreen(
                movieId = route.id,
                viewModel = movieDetailsViewModel,
                watchlistViewModel = watchlistViewModel,
                authViewModel = authViewModel,
                navController = navController
            )
        }

        composable<Routes.ReviewsScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.ReviewsScreen>()
            val reviewsViewModel: ReviewsViewModel = viewModel()
            ReviewsScreen(
                movieId = route.movieId,
                detailsViewModel = movieDetailsViewModel,
                reviewsViewModel = reviewsViewModel,
                navController = navController
            )
        }

        composable<Routes.WriteReviewScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.WriteReviewScreen>()
            WriteReviewScreen(
                movieId = route.movieId,
                viewModel = movieDetailsViewModel,
                authViewModel = authViewModel,
                navController = navController
            )
        }

        composable<Routes.SeeMoreScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.SeeMoreScreen>()
            val seeMoreViewModel: SeeMoreViewModel = viewModel()
            SeeMoreScreen(
                category = route.category,
                viewModel = seeMoreViewModel,
                navController = navController
            )
        }

        // ── Genre Movies Screen ───────────────────────────────────────
        composable<Routes.GenreMoviesScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.GenreMoviesScreen>()
            val genreMoviesViewModel: GenreMoviesViewModel = viewModel()
            GenreMoviesScreen(
                genreId = route.genreId,
                genreName = route.genreName,
                navController = navController,
                viewModel = genreMoviesViewModel
            )
        }

        composable<Routes.DisplayImages> { backStackEntry ->
            val route = backStackEntry.toRoute<Routes.DisplayImages>()
            DisplayImages(route.imagesPath, route.initialIndex, navController)
        }
    }
}