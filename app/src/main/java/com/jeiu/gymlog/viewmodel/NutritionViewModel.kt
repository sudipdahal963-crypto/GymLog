package com.jeiu.gymlog.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jeiu.gymlog.data.database.AppDatabase
import com.jeiu.gymlog.data.entity.NutritionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class NutritionViewModel(application: Application) : AndroidViewModel(application) {

    private val nutritionDao = AppDatabase.getInstance(application).nutritionDao()

    /** Today's total protein in grams, updated reactively from DB. */
    private val _todayProtein = MutableStateFlow(0)
    val todayProtein: StateFlow<Int> = _todayProtein.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            nutritionDao.getTotalProteinByDate(todayString()).collect { total ->
                _todayProtein.value = total ?: 0
            }
        }
    }

    /** Add protein grams to today's total. */
    fun addProtein(grams: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val existing = nutritionDao.getNutritionByDate(todayString())
            if (existing != null) {
                nutritionDao.update(existing.copy(totalProtein = existing.totalProtein + grams))
            } else {
                nutritionDao.insert(NutritionEntity(date = todayString(), totalProtein = grams))
            }
        }
    }

    private fun todayString() = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)
}
