package com.jeiu.gymlog.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.jeiu.gymlog.data.dao.NutritionDao
import com.jeiu.gymlog.data.dao.WorkoutDao
import com.jeiu.gymlog.data.entity.NutritionEntity
import com.jeiu.gymlog.data.entity.WorkoutEntity

/**
 * Room database for the GymLog app.
 * Contains two tables: workout_table and nutrition_table.
 */
@Database(
    entities = [WorkoutEntity::class, NutritionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun workoutDao(): WorkoutDao
    abstract fun nutritionDao(): NutritionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Returns the singleton database instance.
         * Uses the double-checked locking pattern for thread-safety.
         */
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gymlog_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
