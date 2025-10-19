package com.example.ureclive

import com.google.gson.annotations.SerializedName

// Updated Exercise data class to include the nested Equipment object
data class Exercise(
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String,
    @SerializedName("machineId") val machineId: Int,
    @SerializedName("order") val order: Int,
    @SerializedName("equipment") val equipment: Equipment
)