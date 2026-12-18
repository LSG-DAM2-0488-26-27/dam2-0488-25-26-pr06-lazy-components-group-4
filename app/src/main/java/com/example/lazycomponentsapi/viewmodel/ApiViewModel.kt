package com.example.lazycomponentsapi.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.lazycomponentsapi.model.megadex

class ApiViewModel: ViewModel() {
    //Variable solo accesible desde el viewmodel
    private val item1 = MutableLiveData(megadex("", 1))

    private val listaAPI = MutableLiveData(mutableListOf<megadex>())
    val valorNumeric: LiveData<MutableList<megadex>> = listaAPI
}