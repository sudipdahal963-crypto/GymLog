package com.jeiu.gymlog.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.jeiu.gymlog.data.entity.WorkoutEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for workout_table.
 * Uses suspend functions for one-shot operations and Flow for reactive queries.
 */
@Dao
interface WorkoutDao {

    /** Observe all workouts ordered by date descending (newest first). */
    @Query("SELECT * FROM workout_table ORDER BY date DESC, id DESC")
    fun getAllWorkouts(): Flow<List<WorkoutEntity>>

    /** Observe workouts for a specific date. */
    @Query("SELECT * FROM workout_table WHERE date = :date ORDER BY id ASC")
    fun getWorkoutsByDate(date: String): Flow<List<WorkoutEntity>>

    /** Get a single workout by ID (suspend — one-shot). */
    @Query("SELECT * FROM workout_table WHERE id = :id")
    suspend fun getWorkoutById(id: Long): WorkoutEntity?

    /** Insert a new workout; returns the generated row ID. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(workout: WorkoutEntity): Long

    /** Update an existing workout. */
    @Update
    suspend fun update(workout: WorkoutEntity)

    /** Delete a workout. */
    @Delete
    suspend fun delete(workout: WorkoutEntity)

    /** Toggle completion status for a given workout ID. */
    @Query("UPDATE workout_table SET is_completed = NOT is_completed WHERE id = :id")
    suspend fun toggleCompleted(id: Long)
}
