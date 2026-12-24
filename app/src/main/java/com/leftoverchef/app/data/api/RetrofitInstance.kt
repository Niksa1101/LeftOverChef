package com.leftoverchef.app.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Zajednicka Retrofit instanca; kreira se tek pri prvom pozivu API-ja.
object RetrofitInstance {

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(ApiConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api: SpoonacularApi by lazy {
        retrofit.create(SpoonacularApi::class.java)
    }
}