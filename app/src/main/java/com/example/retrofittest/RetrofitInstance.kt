package com.example.retrofittest

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private val retrofit by lazy {
        Retrofit.Builder().baseUrl("https://meme-api.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build() // now retrofit is build
    }
    // now connect RetrofitInstance with api interface
    val apiInterface by lazy {
        retrofit.create(ApiInterface::class.java)
    }
}