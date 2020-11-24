package com.startdown.sayuria.datastores.utils

import com.startdown.sayuria.datastores.api.ISampleService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitApp {
    private const val BASE_URL = "https://api.pokemontcg.io/v1/"

    private val client = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val SAMPLE_SERVICE: ISampleService = client.create(ISampleService::class.java)
}