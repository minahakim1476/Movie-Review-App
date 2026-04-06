package com.droidmaster.moviereviewapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.droidmaster.moviereviewapp.features.auth.AuthViewModel
import com.droidmaster.moviereviewapp.features.home.HomeViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.MovieDetailsViewModel
import com.droidmaster.moviereviewapp.features.profile.ProfileViewModel
import com.droidmaster.moviereviewapp.features.splashscreen.SplashViewModel
import com.droidmaster.moviereviewapp.features.watchlist.WatchlistViewModel
import com.droidmaster.moviereviewapp.navigation.AppNavigation
import com.droidmaster.moviereviewapp.ui.theme.MovieReviewAppTheme

class MainActivity : ComponentActivity() {
    private lateinit var homeViewModel: HomeViewModel
    private lateinit var movieDetailsViewModel: MovieDetailsViewModel
    private lateinit var authViewModel: AuthViewModel
    private lateinit var profileViewModel: ProfileViewModel
    private lateinit var splashViewModel: SplashViewModel
    private lateinit var watchlistViewModel: WatchlistViewModel   // ← ADD

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupViewModels()
        enableEdgeToEdge()
        setContent {
            MovieReviewAppTheme {
                AppNavigation(
                    homeViewModel = homeViewModel,
                    movieDetailsViewModel = movieDetailsViewModel,
                    authViewModel = authViewModel,
                    profileViewModel = profileViewModel,
                    splashViewModel = splashViewModel,
                    watchlistViewModel = watchlistViewModel          // ← ADD
                )
            }
        }
    }

    private fun setupViewModels() {
        homeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        movieDetailsViewModel = ViewModelProvider(this)[MovieDetailsViewModel::class.java]
        authViewModel = ViewModelProvider(this)[AuthViewModel::class.java]
        profileViewModel = ViewModelProvider(this)[ProfileViewModel::class.java]
        splashViewModel = ViewModelProvider(this)[SplashViewModel::class.java]
        watchlistViewModel = ViewModelProvider(this)[WatchlistViewModel::class.java]  // ← ADD
    }
}