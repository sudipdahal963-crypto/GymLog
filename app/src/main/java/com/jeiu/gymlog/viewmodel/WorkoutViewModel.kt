package com.jeiu.gymlog.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jeiu.gymlog.data.database.AppDatabase
import com.jeiu.gymlog.data.entity.WorkoutEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * ViewModel for all workout operations.
 * Exposes workout data as StateFlow for reactive UI updates.
 */
class WorkoutViewModel(application: Application) : AndroidViewModel(application) {

    private val workoutDao = AppDatabase.getInstance(application).workoutDao()

    // ── State holders ──────────────────────────────────────────

    /** All workouts, newest first. */
    private val _allWorkouts = MutableStateFlow<List<WorkoutEntity>>(emptyList())
    val allWorkouts: StateFlow<List<WorkoutEntity>> = _allWorkouts.asStateFlow()

    /** Workouts for a specific date. */
    private val _workoutsByDate = MutableStateFlow<List<WorkoutEntity>>(emptyList())
    val workoutsByDate: StateFlow<List<WorkoutEntity>> = _workoutsByDate.asStateFlow()

    /** Single workout detail (for the detail screen). */
    private val _selectedWorkout = MutableStateFlow<WorkoutEntity?>(null)
    val selectedWorkout: StateFlow<WorkoutEntity?> = _selectedWorkout.asStateFlow()

    init {
        // Collect all workouts reactively
        viewModelScope.launch(Dispatchers.IO) {
            workoutDao.getAllWorkouts().collect { workouts ->
                _allWorkouts.value = workouts
            }
        }
    }

    // ── Public API ─────────────────────────────────────────────

    /** Load workouts for a given date. */
    fun loadWorkoutsByDate(date: String) {
        viewModelScope.launch(Dispatchers.IO) {
            workoutDao.getWorkoutsByDate(date).collect { workouts ->
                _workoutsByDate.value = workouts
            }
        }
    }

    /** Load a single workout by ID (for the detail screen). */
    fun loadWorkoutById(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            _selectedWorkout.value = workoutDao.getWorkoutById(id)
        }
    }

    /** Add a new workout entry. */
    fun addWorkout(
        exerciseName: String,
        targetSets: Int,
        targetReps: Int,
        date: String = todayString()
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            workoutDao.insert(
                WorkoutEntity(
                    exerciseName = exerciseName,
                    targetSets = targetSets,
                    targetReps = targetReps,
                    date = date
                )
            )
        }
    }

    /** Toggle the completion checkbox for a workout. */
    fun toggleCompleted(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            workoutDao.toggleCompleted(id)
        }
    }

    /** Delete a workout. */
    fun deleteWorkout(workout: WorkoutEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            workoutDao.delete(workout)
        }
    }

    /** Helper: returns today's date as "YYYY-MM-DD". */
    private fun todayString(): String =
        LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
}
