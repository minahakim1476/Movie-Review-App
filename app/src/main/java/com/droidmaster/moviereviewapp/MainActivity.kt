package com.droidmaster.moviereviewapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.droidmaster.moviereviewapp.features.home.HomeViewModel
import com.droidmaster.moviereviewapp.features.moviedetails.MovieDetailsViewModel
import com.droidmaster.moviereviewapp.navigation.AppNavigation
import com.droidmaster.moviereviewapp.ui.theme.MovieReviewAppTheme

class MainActivity : ComponentActivity() {
    private lateinit var homeViewModel : HomeViewModel
    private lateinit var movieDetailsViewModel: MovieDetailsViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        homeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        movieDetailsViewModel = ViewModelProvider(this)[MovieDetailsViewModel::class.java]
        enableEdgeToEdge()
        setContent {
            MovieReviewAppTheme {
                AppNavigation(homeViewModel , movieDetailsViewModel)
            }
        }
    }
}
