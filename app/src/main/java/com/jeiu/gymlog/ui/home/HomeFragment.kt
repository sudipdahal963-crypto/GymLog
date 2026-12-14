package com.jeiu.gymlog.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.jeiu.gymlog.R
import com.jeiu.gymlog.databinding.FragmentHomeBinding
import com.jeiu.gymlog.viewmodel.NutritionViewModel
import com.jeiu.gymlog.viewmodel.WorkoutViewModel
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val workoutVM: WorkoutViewModel by viewModels()
    private val nutritionVM: NutritionViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Workout progress bar
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                workoutVM.allWorkouts.collect { workouts ->
                    val total = workouts.size
                    val completed = workouts.count { it.isCompleted }
                    val pct = if (total > 0) (completed * 100) / total else 0
                    binding.pbWorkoutProgress.progress = pct
                    binding.tvWorkoutProgress.text = "$pct%"
                }
            }
        }

        // Protein progress bar
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                nutritionVM.todayProtein.collect { grams ->
                    val goal = 150
                    val pct = if (goal > 0) (grams * 100) / goal else 0
                    binding.pbProteinProgress.progress = pct.coerceAtMost(100)
                    binding.tvProteinProgress.text = "${pct.coerceAtMost(100)}%"
                    binding.tvProteinGrams.text = "$grams g / $goal g"
                }
            }
        }

        binding.btnGoToWorkouts.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_workoutList)
        }
        binding.btnGoToNutrition.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_nutrition)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
