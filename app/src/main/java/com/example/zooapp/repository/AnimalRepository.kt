package com.example.zooapp.repository

import com.example.zooapp.data.local.AnimalDao
import com.example.zooapp.data.local.AnimalEntity
import com.example.zooapp.data.remote.RetrofitClient

class AnimalRepository(private val dao: AnimalDao) {

    suspend fun getLocal() = dao.getAll()

    suspend fun fetchRemote() {
        val response = RetrofitClient.api.getAnimales()
        if (response.isSuccessful) {
            val data = response.body() ?: emptyList()
            dao.insertAll(data.map {
                AnimalEntity(
                    it.id, it.nombre, it.especie,
                    it.habitat, it.dieta, it.imagen
                )
            })
        }
    }
}