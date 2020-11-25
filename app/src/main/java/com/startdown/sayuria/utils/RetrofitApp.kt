package com.startdown.sayuria.utils

import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import com.startdown.sayuria.api.IAuthService
import com.startdown.sayuria.api.ICategoryService
import com.startdown.sayuria.api.ISampleService
import okhttp3.Headers
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.*

object RetrofitApp {
    private const val BASE_URL = "https://415dcc1c7441.ngrok.io/"

    private val client: Retrofit


    val SAMPLE_SERVICE: ISampleService
    val AUTH_SERVICE: IAuthService
    val CATEGORY_SERVICE: ICategoryService


    init {
        val clientBuilder = OkHttpClient.Builder()

        val headerAuthorizationInterceptor = Interceptor { chain ->
            var request = chain.request()
            if(Session.authToken != null){
                val headers: Headers =
                    request.headers().newBuilder().add("Authorization", Session.authToken).build()
                request = request.newBuilder().headers(headers).build()

            }

            chain.proceed(request)
        }

        clientBuilder.addInterceptor(headerAuthorizationInterceptor)

        val builder = GsonBuilder()

        builder.registerTypeAdapter(
            Date::class.java,
            JsonDeserializer { json, typeOfT, context -> Date(json.asJsonPrimitive.asLong) })

        client = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(clientBuilder.build())
            .addConverterFactory(GsonConverterFactory.create(builder.create()))
            .build()


        SAMPLE_SERVICE = client.create(ISampleService::class.java)
        AUTH_SERVICE = client.create(IAuthService::class.java)
        CATEGORY_SERVICE = client.create(ICategoryService::class.java)

    }

}