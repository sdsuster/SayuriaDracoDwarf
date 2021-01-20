package com.startdown.generalnetwork.utils

import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import okhttp3.Headers
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.SocketTimeoutException
import java.util.*
import java.util.concurrent.TimeUnit

object RetrofitApp {
//    private const val BASE_URL = "https://415dcc1c7441.ngrok.io/"
    private const val BASE_URL = "http://192.168.100.3:8080/"

    val client: Retrofit



    init {
        val clientBuilder = OkHttpClient.Builder()

        val headerAuthorizationInterceptor = Interceptor { chain ->
            try {
                var request = chain.request()
                if(Session.authToken != null){
                    val headers: Headers =
                        request.headers().newBuilder().add("Authorization", "Bearer "+Session.authToken).build()
                    request = request.newBuilder().headers(headers).build()

                }

                chain.proceed(request)
            }catch (e: SocketTimeoutException){
                chain.proceed(chain.request())
            }
        }

        clientBuilder.addInterceptor(headerAuthorizationInterceptor)
        clientBuilder.readTimeout(30L, TimeUnit.SECONDS)
        val builder = GsonBuilder()

        builder.registerTypeAdapter(
            Date::class.java,
            JsonDeserializer { json, _, _ -> Date(json.asJsonPrimitive.asLong) })

        client = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(clientBuilder.build())
            .addConverterFactory(GsonConverterFactory.create(builder.create()))
            .build()


    }

}