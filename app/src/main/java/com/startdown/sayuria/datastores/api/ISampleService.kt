package com.startdown.sayuria.datastores.api

import com.startdown.sayuria.models.Sample
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ISampleService {
    @GET("https://api.pokemontcg.io/v1/cards")
    suspend fun getCards(@Query("set") set: String): Response<Sample.SampleResponse>

    @GET("https://api.pokemontcg.io/v1/sets")
    suspend fun getSets(): Response<Sample.SampleResponse>
}