package com.droidmaster.moviereviewapp.data.api

import com.droidmaster.moviereviewapp.data.dto.MovieDetailsDto
import com.droidmaster.moviereviewapp.data.dto.MovieImagesDto
import com.droidmaster.moviereviewapp.data.dto.MovieListDto
import com.droidmaster.moviereviewapp.data.dto.MovieRecommendationsDto
import com.droidmaster.moviereviewapp.data.dto.MovieReviewDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieAPI {
    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(): MovieListDto

    @GET("movie/popular")
    suspend fun getUpcomingMovies(): MovieListDto

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(): MovieListDto

    @GET("movie/upcoming")
    suspend fun getPopularMovies(): MovieListDto

    @GET("movie/{movie_id}/images")
    suspend fun getMovieImages(@Path("movie_id") movieId: Int): MovieImagesDto

    @GET("movie/{movie_id}/reviews")
    suspend fun getMovieReviews(@Path("movie_id") movieId: Int): MovieReviewDto

    @GET("movie/{movie_id}/recommendations")
    suspend fun getMovieRecommendations(@Path("movie_id") movieId: Int): MovieRecommendationsDto

    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(@Path("movie_id") movieId: Int): MovieDetailsDto

    @GET("search/movie")
    suspend fun searchMovies(@Query("query") query: String): MovieListDto

    @GET("discover/movie")
    suspend fun getMoviesByGenre(@Query("with_genres") genreId: Int): MovieListDto
}
