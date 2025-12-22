package com.example.beemovie.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.example.beemovie.R
import com.example.beemovie.databinding.FragmentMovieDetailBinding
import com.example.beemovie.ui.viewmodel.MovieDetailViewModel

/**
 * Movie Detail Fragment
 * Displays detailed information about a movie
 */
class MovieDetailFragment : Fragment() {

    private var _binding: FragmentMovieDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieDetailViewModel by viewModels()
    private var movieId: String? = null

    companion object {
        private const val ARG_MOVIE_ID = "movie_id"

        fun newInstance(movieId: String): MovieDetailFragment {
            return MovieDetailFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_MOVIE_ID, movieId)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        movieId = arguments?.getString(ARG_MOVIE_ID)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupToolbar()
        setupFavoriteButton()
        observeViewModel()

        movieId?.let { viewModel.loadMovieDetail(it) }
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun setupFavoriteButton() {
        binding.btnFavorite.setOnClickListener {
            viewModel.toggleFavorite()
        }
    }

    private fun observeViewModel() {
        viewModel.movie.observe(viewLifecycleOwner) { movie ->
            movie?.let {
                binding.contentLayout.visibility = View.VISIBLE

                binding.tvTitle.text = it.title
                binding.tvYear.text = it.year
                binding.tvRating.text = "⭐ ${it.imdbRating ?: "N/A"}/10"
                binding.tvGenre.text = it.genre ?: "N/A"
                binding.tvRuntime.text = "⏱ ${it.runtime ?: "N/A"}"
                binding.tvPlot.text = it.plot ?: "No plot available"
                binding.tvDirector.text = it.director ?: "N/A"
                binding.tvActors.text = it.actors ?: "N/A"

                Glide.with(requireContext())
                    .load(it.poster)
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .error(R.drawable.ic_launcher_foreground)
                    .into(binding.ivPoster)
            }
        }

        viewModel.isFavorite.observe(viewLifecycleOwner) { isFavorite ->
            updateFavoriteButton(isFavorite)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.contentLayout.visibility = if (isLoading) View.GONE else View.VISIBLE
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                viewModel.clearError()
            }
        }

        viewModel.favoriteToggled.observe(viewLifecycleOwner) { isFavorite ->
            val message = if (isFavorite) {
                "Added to favorites"
            } else {
                "Removed from favorites"
            }
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateFavoriteButton(isFavorite: Boolean) {
        if (isFavorite) {
            binding.btnFavorite.text = "Remove from Favorites"
            binding.btnFavorite.icon = ContextCompat.getDrawable(
                requireContext(),
                android.R.drawable.star_big_on
            )
        } else {
            binding.btnFavorite.text = "Add to Favorites"
            binding.btnFavorite.icon = ContextCompat.getDrawable(
                requireContext(),
                android.R.drawable.star_big_off
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

