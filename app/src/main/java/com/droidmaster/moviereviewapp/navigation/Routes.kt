package com.droidmaster.moviereviewapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    object SplashScreen : Routes()

    @Serializable
    object onBoardingScreen1 : Routes()

    @Serializable
    object onBoardingScreen2 : Routes()

    @Serializable
    object LoginScreen : Routes()

    @Serializable
    object SignUpScreen : Routes()

    @Serializable
    object HomeScreen : Routes()

    @Serializable
    data class MovieDetailsScreen(val id: Int) : Routes()

    @Serializable
    data class ReviewsScreen(val movieId: Int) : Routes()

    @Serializable
    data class WriteReviewScreen(val movieId: Int) : Routes()

    @Serializable
    object ProfileScreen : Routes()

    @Serializable
    object EditProfileScreen : Routes()

    @Serializable
    object SearchScreen : Routes()

    @Serializable
    object FavouriteScreen : Routes()

    @Serializable
    data class SeeMoreScreen(val category: String) : Routes()

    @Serializable
    data class GenreMoviesScreen(val genreId: Int, val genreName: String) : Routes()

    @Serializable
    data class DisplayImages(val imagesPath: List<String>, val initialIndex: Int) : Routes()
}