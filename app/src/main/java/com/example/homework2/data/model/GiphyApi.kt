package com.example.homework2.data.model

import retrofit2.http.GET
import retrofit2.http.Query
import com.example.homework2.data.model.GiphyResponse

interface GiphyApi {
    @GET("v1/gifs/trending")
    suspend fun getTrendingGifs(
        @Query("api_key") apiKey: String,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): GiphyResponse
}