package com.example.jokeapplication.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.jokeapplication.model.JokeModel
import com.example.jokeapplication.service.JokeApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class JokeViewModel(application: Application) : AndroidViewModel(application) {

    private val BASE_URL = "https://raw.githubusercontent.com/"
    val jokeModels = mutableStateOf<List<JokeModel>>(listOf())
    val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(JokeApi::class.java)


    fun loaddata() {
        viewModelScope.launch(Dispatchers.IO) {
            jokeModels.value = retrofit.getData()
        }
    }

}