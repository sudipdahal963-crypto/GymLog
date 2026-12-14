package com.jeiu.gymlog.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.jeiu.gymlog.data.entity.WorkoutEntity
import com.jeiu.gymlog.databinding.ItemWorkoutBinding

/**
 * RecyclerView adapter for workout items.
 * Uses ListAdapter + DiffUtil for efficient list updates.
 *
 * Callbacks:
 * - onCheckToggle(id) — fires when the checkbox is tapped.
 * - onItemClick(workout) — fires when the row itself is tapped (e.g., to open detail).
 */
class WorkoutAdapter(
    private val onCheckToggle: (Long) -> Unit,
    private val onItemClick: (WorkoutEntity) -> Unit
) : ListAdapter<WorkoutEntity, WorkoutAdapter.ViewHolder>(DiffCallback) {

    // ── DiffUtil ───────────────────────────────────────────────
    companion object DiffCallback : DiffUtil.ItemCallback<WorkoutEntity>() {
        override fun areItemsTheSame(old: WorkoutEntity, new: WorkoutEntity): Boolean =
            old.id == new.id

        override fun areContentsTheSame(old: WorkoutEntity, new: WorkoutEntity): Boolean =
            old == new
    }

    // ── ViewHolder ─────────────────────────────────────────────
    inner class ViewHolder(private val binding: ItemWorkoutBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(workout: WorkoutEntity) {
            binding.apply {
                tvExerciseName.text = workout.exerciseName
                tvSetsReps.text = "${workout.targetSets} Sets / ${workout.targetReps} Reps"
                cbCompleted.isChecked = workout.isCompleted

                // Toggle completion on checkbox tap
                cbCompleted.setOnCheckedChangeListener(null) // avoid re-trigger during bind
                cbCompleted.setOnCheckedChangeListener { _, _ ->
                    onCheckToggle(workout.id)
                }

                // Navigate to detail on row tap
                root.setOnClickListener {
                    onItemClick(workout)
                }
            }
        }
    }

    // ── Lifecycle ──────────────────────────────────────────────
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWorkoutBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
