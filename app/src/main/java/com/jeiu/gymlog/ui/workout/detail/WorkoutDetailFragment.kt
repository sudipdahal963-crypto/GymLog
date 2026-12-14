package com.jeiu.gymlog.ui.workout.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.jeiu.gymlog.databinding.FragmentWorkoutDetailBinding
import com.jeiu.gymlog.viewmodel.WorkoutViewModel

/**
 * Screen 3 — Add New Workout (matches midterm spec).
 * User enters exercise name, sets, and reps, then clicks Save.
 */
class WorkoutDetailFragment : Fragment() {

    private var _binding: FragmentWorkoutDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: WorkoutViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWorkoutDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCancel.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etExerciseName.text.toString().trim()
            val sets = binding.etTargetSets.text.toString().trim().toIntOrNull() ?: 0
            val reps = binding.etTargetReps.text.toString().trim().toIntOrNull() ?: 0

            if (name.isBlank() || sets <= 0 || reps <= 0) {
                Toast.makeText(requireContext(), "Fill all fields correctly", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.addWorkout(name, sets, reps)
            Toast.makeText(requireContext(), "Saved!", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
