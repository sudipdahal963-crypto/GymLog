package com.jeiu.gymlog.ui.workout.list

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
import com.jeiu.gymlog.databinding.FragmentWorkoutListBinding
import com.jeiu.gymlog.ui.adapter.WorkoutAdapter
import com.jeiu.gymlog.viewmodel.WorkoutViewModel
import kotlinx.coroutines.launch

class WorkoutListFragment : Fragment() {

    private var _binding: FragmentWorkoutListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: WorkoutViewModel by viewModels()
    private lateinit var adapter: WorkoutAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWorkoutListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = WorkoutAdapter(
            onCheckToggle = { id -> viewModel.toggleCompleted(id) },
            onItemClick = { /* no detail screen — spec doesn't need it */ }
        )
        binding.rvWorkouts.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allWorkouts.collect { workouts ->
                    adapter.submitList(workouts)
                }
            }
        }

        // FAB navigates to Add Workout screen (matching spec)
        binding.fabAddWorkout.setOnClickListener {
            findNavController().navigate(R.id.action_workoutList_to_workoutDetail)
        }

        binding.etDateFilter.setOnEditorActionListener { _, _, _ ->
            val date = binding.etDateFilter.text.toString().trim()
            if (date.isNotBlank()) viewModel.loadWorkoutsByDate(date)
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
