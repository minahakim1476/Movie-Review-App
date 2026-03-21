package com.droidmaster.moviereviewapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    object onBoardingScreen1 : Routes()
    object onBoardingScreen2 : Routes()
    object LoginScreen : Routes()
    object SignUpScreen : Routes()
    object HomeScreen : Routes()
    object MovieDetailsScreen : Routes()
    object ProfileScreen : Routes()
    object SearchScreen : Routes()
    object FavouriteScreen : Routes()
}