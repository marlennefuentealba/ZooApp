package com.example.zooapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.zooapp.repository.AnimalRepository
import kotlinx.coroutines.launch

class AnimalViewModel(private val repo: AnimalRepository) : ViewModel() {

    fun cargarDatos() {
        viewModelScope.launch {
            repo.fetchRemote()
        }
    }
}