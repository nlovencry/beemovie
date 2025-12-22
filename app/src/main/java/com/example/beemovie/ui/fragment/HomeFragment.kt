package com.example.beemovie.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.example.beemovie.databinding.FragmentHomeBinding
import com.example.beemovie.ui.adapter.MovieAdapter
import com.example.beemovie.ui.viewmodel.HomeViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Home Fragment - Movie Search Screen
 * Displays search interface and movie results
 */
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()
    private lateinit var movieAdapter: MovieAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearchListener()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        movieAdapter = MovieAdapter { movie ->
            // Navigate to detail fragment
            val fragment = MovieDetailFragment.newInstance(movie.imdbId)
            parentFragmentManager.beginTransaction()
                .replace(android.R.id.content, fragment)
                .addToBackStack(null)
                .commit()
        }

        binding.rvMovies.apply {
            adapter = movieAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }

    private fun setupSearchListener() {
        var searchJob: Job? = null

        binding.etSearch.addTextChangedListener { text ->
            searchJob?.cancel()
            searchJob = MainScope().launch {
                delay(500) // Debounce
                val query = text?.toString()?.trim() ?: ""
                if (query.length >= 3) {
                    viewModel.searchMovies(query)
                } else if (query.isEmpty()) {
                    // Reload popular movies when search is cleared
                    viewModel.loadPopularMovies()
                }
            }
        }

        binding.searchLayout.setEndIconOnClickListener {
            val query = binding.etSearch.text?.toString()?.trim() ?: ""
            if (query.length >= 3) {
                viewModel.searchMovies(query)
            }
        }
    }

    private fun observeViewModel() {
        viewModel.searchResults.observe(viewLifecycleOwner) { movies ->
            if (movies.isEmpty()) {
                binding.rvMovies.visibility = View.GONE
                binding.tvEmptyState.visibility = View.VISIBLE
                binding.tvEmptyState.text = "Search for movies to see results"
            } else {
                binding.rvMovies.visibility = View.VISIBLE
                binding.tvEmptyState.visibility = View.GONE
                movieAdapter.submitList(movies)
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            // Hide empty state while loading
            if (isLoading) {
                binding.tvEmptyState.visibility = View.GONE
            }
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                viewModel.clearError()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

