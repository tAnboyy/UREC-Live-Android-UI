package com.example.ureclive

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class ExerciseListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var exerciseAdapter: ExerciseAdapter
    private var exercises: MutableList<Exercise> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise_list)

        val muscleGroupName = intent.getStringExtra("MUSCLE_GROUP_NAME") ?: "Exercises"
        supportActionBar?.title = muscleGroupName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setupRecyclerView()
        fetchExercises(muscleGroupName)
    }

    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.recyclerViewExercises)
        exerciseAdapter = ExerciseAdapter(exercises) { selectedExercise ->
            val intent = Intent(this, ExerciseDetailActivity::class.java)
            intent.putExtra("EXERCISE_NAME", selectedExercise.name)
            startActivity(intent)
        }
        recyclerView.adapter = exerciseAdapter
    }

    private fun fetchExercises(group: String) {
        lifecycleScope.launch {
            try {
                // *** KEY CHANGE IS HERE ***
                // 1. Get the response object from the API call.
                val apiResponse = RetrofitClient.instance.getExercisesByGroup(group)

                // 2. Extract the list of exercises from the response object.
                val exerciseList = apiResponse.exercises

                // Sort the list by the "order" property
                val sortedList = exerciseList.sortedBy { it.order }

                exercises.clear()
                // Add the sorted list to the adapter's data source
                exercises.addAll(sortedList)
                exerciseAdapter.notifyDataSetChanged()

            } catch (e: Exception) {
                Log.e("ExerciseListActivity", "Error fetching exercises", e)
                Toast.makeText(
                    this@ExerciseListActivity,
                    "Failed to load exercises: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
