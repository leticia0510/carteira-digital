package com.avanade.carteiradigital.data.remote

import com.avanade.carteiradigital.data.remote.api.TransacaoApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL =
        "https://6a16025091ff9a63de091590.mockapi.io/api/v1/"

    private val retrofit by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
    }

    val transacaoApi: TransacaoApi by lazy {
        retrofit.create(TransacaoApi::class.java)
    }
}