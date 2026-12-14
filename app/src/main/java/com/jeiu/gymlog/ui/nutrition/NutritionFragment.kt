package com.jeiu.gymlog.ui.nutrition

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.jeiu.gymlog.databinding.FragmentNutritionBinding
import com.jeiu.gymlog.viewmodel.NutritionViewModel
import kotlinx.coroutines.launch

class NutritionFragment : Fragment() {

    private var _binding: FragmentNutritionBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NutritionViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNutritionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.todayProtein.collect { grams ->
                    binding.tvTodayProtein.text = "$grams g"
                }
            }
        }

        binding.btnSaveProtein.setOnClickListener {
            val input = binding.etProtein.text.toString().trim()
            val grams = input.toIntOrNull()
            if (grams == null || grams <= 0) {
                Toast.makeText(requireContext(), "Enter a valid number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.addProtein(grams)
            binding.etProtein.text?.clear()
            Toast.makeText(requireContext(), "Added $grams g!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
