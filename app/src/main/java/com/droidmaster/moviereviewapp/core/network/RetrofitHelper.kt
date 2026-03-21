package com.droidmaster.moviereviewapp.core.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHelper {

    private const val BASE_URL = "https://api.themoviedb.org/3/"
    val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(AuthInterceptor.okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun getInstance(): Retrofit = retrofit
}