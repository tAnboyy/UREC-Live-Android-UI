package com.example.ureclive

import com.google.gson.annotations.SerializedName

// This class represents the nested "equipment" object inside each exercise
data class Equipment(
    @SerializedName("machineId") val machineId: Int,
    @SerializedName("name") val equipmentName: String,
    @SerializedName("machinesAvailable") val machinesAvailable: Int,
    @SerializedName("totalMachines") val totalMachines: Int
)

// This class represents the top-level JSON object returned by the API
data class ExerciseApiResponse(
    @SerializedName("group") val group: String,
    @SerializedName("exercises") val exercises: List<Exercise>
)
