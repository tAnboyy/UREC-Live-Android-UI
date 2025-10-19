package com.example.ureclive.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.ureclive.MuscleGroup
import com.example.ureclive.MuscleGroupAdapter
import com.example.ureclive.databinding.FragmentHomeBinding
import com.example.ureclive.ExerciseListActivity // We will create this next

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Create the data
        val muscleGroups = listOf(
            MuscleGroup("Chest"),
            MuscleGroup("Back"),
            MuscleGroup("Shoulders"),
            MuscleGroup("Arms"),
            MuscleGroup("Legs"),
            MuscleGroup("Calves")
        )

        // 2. Create the adapter with a click listener
        val muscleGroupAdapter = MuscleGroupAdapter(muscleGroups) { muscleGroup ->
            // This is what happens when a card is clicked
            val intent = Intent(activity, ExerciseListActivity::class.java)
            intent.putExtra("MUSCLE_GROUP_NAME", muscleGroup.name) // Pass data to the new activity
            startActivity(intent)
        }

        // 3. Set the adapter on the RecyclerView
        binding.recyclerViewMuscleGroups.adapter = muscleGroupAdapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
