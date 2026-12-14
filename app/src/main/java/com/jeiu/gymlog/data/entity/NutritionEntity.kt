package com.jeiu.gymlog.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity for the nutrition_table (matching midterm spec).
 *
 * @param id           Auto-generated primary key.
 * @param date         Date string in "YYYY-MM-DD" format.
 * @param totalProtein Total grams of protein consumed that day.
 */
@Entity(tableName = "nutrition_table")
data class NutritionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "date")
    val date: String,

    @ColumnInfo(name = "total_protein")
    val totalProtein: Int = 0
)
