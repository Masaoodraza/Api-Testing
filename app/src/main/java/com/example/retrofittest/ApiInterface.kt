package com.example.retrofittest

import com.example.retrofittest.responseDataClass
import retrofit2.Call
import retrofit2.http.GET

interface ApiInterface {
    @GET("gimme")
    fun getData(): Call<responseDataClass>
}