package com.jeiu.gymlog.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.jeiu.gymlog.data.entity.NutritionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NutritionDao {

    /** Observe all nutrition entries ordered by date descending. */
    @Query("SELECT * FROM nutrition_table ORDER BY date DESC")
    fun getAllNutrition(): Flow<List<NutritionEntity>>

    /** Get nutrition for a specific date (suspend — one-shot). */
    @Query("SELECT * FROM nutrition_table WHERE date = :date LIMIT 1")
    suspend fun getNutritionByDate(date: String): NutritionEntity?

    /** Insert a new nutrition entry. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(nutrition: NutritionEntity): Long

    /** Update an existing entry. */
    @Update
    suspend fun update(nutrition: NutritionEntity)

    /** Delete by ID. */
    @Query("DELETE FROM nutrition_table WHERE id = :id")
    suspend fun deleteById(id: Long)

    /** Get total protein for today. */
    @Query("SELECT SUM(total_protein) FROM nutrition_table WHERE date = :date")
    fun getTotalProteinByDate(date: String): Flow<Int?>
}
