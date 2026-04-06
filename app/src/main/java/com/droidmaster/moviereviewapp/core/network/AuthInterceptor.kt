package com.droidmaster.moviereviewapp.core.network

import okhttp3.Interceptor
import okhttp3.OkHttpClient

object AuthInterceptor {
    val interceptor = Interceptor { chain ->
        val original = chain.request()
        val urlBuilder = original.url.newBuilder()
            .addQueryParameter("include_adult", "false")

        // Certification + genre filter only works on /discover endpoint
        val path = original.url.encodedPath
        if (path.contains("/discover/") || path.contains("/search/")) {
            urlBuilder
                .addQueryParameter("certification_country", "US")
                .addQueryParameter("certification.lte", "PG-13")
        }

        val url = urlBuilder.build()

        val request = original.newBuilder()
            .url(url)
            .addHeader(
                "Authorization",
                "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJiNGRjYWYyNDQwNTI2MDdkMjhjNjMxMTFkYjk3Y2Y2MCIsIm5iZiI6MTc2OTUxNjY0Ni4zMDIsInN1YiI6IjY5NzhhZTY2NGVjYzYzNzJlMWEzN2M0ZCIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.yQEl1wXEjC2Z-DRD5bsrWs9d0GcqyDozE5y0nEJ0SQw"
            )
            .addHeader("Accept", "application/json")
            .build()
        chain.proceed(request)
    }

    val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(interceptor)
        .build()
}