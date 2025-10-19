package com.example.ureclive

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class ExerciseAdapter(
    private val exercises: List<Exercise>,
    private val onExerciseClick: (Exercise) -> Unit
) : RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder>() {

    inner class ExerciseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.exerciseNameTextView)
        private val descriptionTextView: TextView = itemView.findViewById(R.id.exerciseDescriptionTextView)
        private val machineIdTextView: TextView = itemView.findViewById(R.id.machineIdTextView)
        private val availabilityTextView: TextView = itemView.findViewById(R.id.availabilityTextView)

        fun bind(exercise: Exercise) {
            nameTextView.text = exercise.name
            descriptionTextView.text = exercise.description

            // Check if equipment information is available
            if (exercise.equipment != null) {
                // --- EQUIPMENT EXISTS ---
                availabilityTextView.text = "${exercise.equipment.machinesAvailable}/${exercise.equipment.totalMachines}"
                availabilityTextView.visibility = View.VISIBLE // Make sure it's visible

                val isAvailable = exercise.equipment.machinesAvailable > 0

                if (isAvailable) {
                    // ITEM IS AVAILABLE
                    machineIdTextView.text = "Machine ID - ${exercise.machineId}"
                    availabilityTextView.setTextColor(ContextCompat.getColor(itemView.context, R.color.green))
                    itemView.alpha = 1.0f
                    itemView.isClickable = true
                    itemView.isFocusable = true
                    itemView.setOnClickListener { onExerciseClick(exercise) }
                } else {
                    // ITEM IS UNAVAILABLE
                    machineIdTextView.text = "Not Free"
                    availabilityTextView.setTextColor(Color.RED)
                    itemView.alpha = 0.5f
                    itemView.isClickable = false
                    itemView.isFocusable = false
                    itemView.setOnClickListener(null)
                }
            } else {
                // --- EQUIPMENT IS NULL (e.g., for Push-ups) ---
                // This exercise is always "available" as it needs no machine
                machineIdTextView.text = "Bodyweight" // Or hide it: machineIdTextView.visibility = View.GONE
                availabilityTextView.visibility = View.GONE // Hide the availability text
                itemView.alpha = 1.0f // Make sure it's not greyed out
                itemView.isClickable = true
                itemView.isFocusable = true
                itemView.setOnClickListener { onExerciseClick(exercise) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_exercise, parent, false)
        return ExerciseViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        holder.bind(exercises[position])
    }

    override fun getItemCount() = exercises.size
}
