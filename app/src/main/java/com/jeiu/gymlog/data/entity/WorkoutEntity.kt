package com.jeiu.gymlog.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity for the workout_table.
 * Each row represents a single exercise entry in a workout session.
 *
 * @param id           Auto-generated primary key.
 * @param exerciseName The name of the exercise (e.g., "Bench Press").
 * @param targetSets   Planned number of sets.
 * @param targetReps   Planned number of repetitions per set.
 * @param isCompleted  Whether this exercise has been checked off.
 * @param date         The date of the workout in "YYYY-MM-DD" format.
 */
@Entity(tableName = "workout_table")
data class WorkoutEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "exercise_name")
    val exerciseName: String,

    @ColumnInfo(name = "target_sets")
    val targetSets: Int,

    @ColumnInfo(name = "target_reps")
    val targetReps: Int,

    @ColumnInfo(name = "is_completed")
    val isCompleted: Boolean = false,

    @ColumnInfo(name = "date")
    val date: String // Stored as "YYYY-MM-DD" for simple querying
)
