package com.example.ureclive

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    // The endpoint now returns the new wrapper object
    @GET("exercises")
    suspend fun getExercisesByGroup(@Query("group") group: String): ExerciseApiResponse
}
