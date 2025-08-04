package com.example.jokeapplication.service

import com.example.jokeapplication.model.JokeModel

import retrofit2.Response
import retrofit2.http.GET

interface JokeApi {
    @GET("atilsamancioglu/ProgrammingJokesJSON/refs/heads/main/jokes.json")
    suspend fun getData() : List<JokeModel>
}