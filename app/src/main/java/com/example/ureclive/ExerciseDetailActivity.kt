package com.example.ureclive

import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.Group
import com.google.android.material.textfield.TextInputEditText
import java.util.concurrent.TimeUnit

class ExerciseDetailActivity : AppCompatActivity() {

    // UI Views
    private lateinit var repsEditText: TextInputEditText
    private lateinit var setsEditText: TextInputEditText
    private lateinit var startWorkoutButton: Button
    private lateinit var timerTextView: TextView
    private lateinit var timerStatusTextView: TextView
    private lateinit var inputsGroup: Group
    private lateinit var timerGroup: Group

    // NEW: Add button variables
    private lateinit var checkInButton: Button
    private lateinit var checkOutButton: Button


    private var countDownTimer: CountDownTimer? = null

    // Constants for timing
    private val REP_TIME_SECONDS = 3L
    private val BREAK_TIME_SECONDS = 20L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise_detail)

        val exerciseName = intent.getStringExtra("EXERCISE_NAME") ?: "Exercise Detail"

        // Setup Action Bar
        supportActionBar?.title = exerciseName
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Initialize Views
        repsEditText = findViewById(R.id.repsEditText)
        setsEditText = findViewById(R.id.setsEditText)
        startWorkoutButton = findViewById(R.id.startWorkoutButton)
        timerTextView = findViewById(R.id.timerTextView)
        timerStatusTextView = findViewById(R.id.timerStatusTextView)
        inputsGroup = findViewById(R.id.inputsGroup)
        timerGroup = findViewById(R.id.timerGroup)
        findViewById<TextView>(R.id.exerciseDetailName).text = exerciseName

        // NEW: Initialize new buttons
        checkInButton = findViewById(R.id.checkInButton)
        checkOutButton = findViewById(R.id.checkOutButton)


        // --- OnClickListener for the Reps/Sets workout ---
        startWorkoutButton.setOnClickListener {
            val repsString = repsEditText.text.toString()
            val setsString = setsEditText.text.toString()

            if (repsString.isNotBlank() && setsString.isNotBlank()) {
                val reps = repsString.toInt()
                val sets = setsString.toInt()
                if (reps > 0 && sets > 0) {
                    startWorkout(reps, sets)
                } else {
                    Toast.makeText(this, "Reps and Sets must be greater than 0", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please enter both reps and sets", Toast.LENGTH_SHORT).show()
            }
        }

        // --- NEW: OnClickListeners for Check-in and Check-out ---
        checkInButton.setOnClickListener {
            // In a real app, you would save this timestamp to a database
            Toast.makeText(this, "Checked-in for $exerciseName!", Toast.LENGTH_SHORT).show()
            it.isEnabled = false // Disable the button after clicking
            checkOutButton.isEnabled = true

            // **NEW: Enable the Start Workout button**
            startWorkoutButton.isEnabled = true
        }

        checkOutButton.setOnClickListener {
            // In a real app, you would save this timestamp and calculate the duration
            Toast.makeText(this, "Checked-out from $exerciseName!", Toast.LENGTH_SHORT).show()
            it.isEnabled = false // Disable the button after clicking

            finish() // Takes the user back to ExerciseListActivity
        }
        // Initially disable the check-out button until user checks in
        checkOutButton.isEnabled = false

        // **NEW: Initially disable the start workout button**
        startWorkoutButton.isEnabled = false
    }

    private fun startWorkout(reps: Int, sets: Int) {
        // Hide input fields and show timer
        inputsGroup.visibility = View.GONE
        timerGroup.visibility = View.VISIBLE

        startSet(1, reps, sets)
    }

    private fun startSet(currentSet: Int, reps: Int, totalSets: Int) {
        timerStatusTextView.text = "Set $currentSet of $totalSets"
        val setDurationMillis = reps * REP_TIME_SECONDS * 1000

        countDownTimer = object : CountDownTimer(setDurationMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                updateTimerUI(millisUntilFinished)
            }

            override fun onFinish() {
                if (currentSet < totalSets) {
                    // If not the last set, start a break
                    startBreak(currentSet, reps, totalSets)
                } else {
                    // Workout finished
                    showSuccessDialog()
                }
            }
        }.start()
    }

    private fun startBreak(completedSet: Int, reps: Int, totalSets: Int) {
        timerStatusTextView.text = "Break Time!"
        val breakDurationMillis = BREAK_TIME_SECONDS * 1000

        countDownTimer = object : CountDownTimer(breakDurationMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                updateTimerUI(millisUntilFinished)
            }

            override fun onFinish() {
                // Start the next set
                startSet(completedSet + 1, reps, totalSets)
            }
        }.start()
    }

    private fun updateTimerUI(millisUntilFinished: Long) {
        val minutes = TimeUnit.MILLISECONDS.toMinutes(millisUntilFinished)
        val seconds = TimeUnit.MILLISECONDS.toSeconds(millisUntilFinished) -
                TimeUnit.MINUTES.toSeconds(minutes)

        timerTextView.text = String.format("%02d:%02d", minutes, seconds)
    }

    private fun showSuccessDialog() {
        AlertDialog.Builder(this)
            .setTitle("Workout Complete!")
            .setMessage("Great job! You've successfully completed your workout.")
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                finish() // Takes the user back to ExerciseListActivity
            }
            .setCancelable(false) // User must click OK
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        // Handle back press
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    override fun onDestroy() {
        super.onDestroy()
        // Always cancel the timer when the activity is destroyed to prevent memory leaks
        countDownTimer?.cancel()
    }
}
