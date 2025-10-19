package com.example.ureclive

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MuscleGroupAdapter(
    private val muscleGroups: List<MuscleGroup>,
    private val onItemClick: (MuscleGroup) -> Unit // Click listener
) : RecyclerView.Adapter<MuscleGroupAdapter.MuscleGroupViewHolder>() {

    // This class holds the views for a single card
    inner class MuscleGroupViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.muscleGroupName)

        fun bind(muscleGroup: MuscleGroup) {
            nameTextView.text = muscleGroup.name
            itemView.setOnClickListener {
                onItemClick(muscleGroup) // Trigger the click listener
            }
        }
    }

    // Creates new views (invoked by the layout manager)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MuscleGroupViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_muscle_group_card, parent, false)
        return MuscleGroupViewHolder(view)
    }

    // Replaces the contents of a view (invoked by the layout manager)
    override fun onBindViewHolder(holder: MuscleGroupViewHolder, position: Int) {
        holder.bind(muscleGroups[position])
    }

    // Returns the size of your dataset (invoked by the layout manager)
    override fun getItemCount() = muscleGroups.size
}
