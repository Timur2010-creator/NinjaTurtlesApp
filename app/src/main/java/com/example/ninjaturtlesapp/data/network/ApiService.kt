package com.example.ninjaturtlesapp.data.network

import com.example.ninjaturtlesapp.data.model.Turtle
import retrofit2.http.GET

interface ApiService {
    @GET("api/v1/turtles")
    suspend fun getTurtles(): List<Turtle>
}