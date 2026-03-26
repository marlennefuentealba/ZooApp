package com.example.zooapp.data.remote

import com.example.zooapp.model.Animal
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("es/animales")
    suspend fun getAnimales(): Response<List<Animal>>

    @GET("es/animales/{id}")
    suspend fun getDetalle(@Path("id") id: Int): Response<Animal>
}