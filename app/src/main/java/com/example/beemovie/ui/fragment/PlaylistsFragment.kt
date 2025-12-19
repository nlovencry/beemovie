package com.example.beemovie.ui.fragment

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.beemovie.databinding.FragmentPlaylistsBinding
import com.example.beemovie.ui.adapter.PlaylistAdapter
import com.example.beemovie.ui.viewmodel.PlaylistViewModel

/**
 * Playlists Fragment - Optional/Creative Feature
 * Allows users to create and manage movie playlists
 */
class PlaylistsFragment : Fragment() {

    private var _binding: FragmentPlaylistsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: PlaylistViewModel by viewModels()
    private lateinit var playlistAdapter: PlaylistAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlaylistsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupFab()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        playlistAdapter = PlaylistAdapter(
            onPlaylistClick = { playlist ->
                // Navigate to playlist detail (you can implement this)
                Toast.makeText(
                    requireContext(),
                    "Playlist: ${playlist.name}",
                    Toast.LENGTH_SHORT
                ).show()
            },
            onPlaylistLongClick = { playlist ->
                showDeleteDialog(playlist)
                true
            }
        )

        binding.rvPlaylists.apply {
            adapter = playlistAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupFab() {
        binding.fabCreatePlaylist.setOnClickListener {
            showCreatePlaylistDialog()
        }
    }

    private fun showCreatePlaylistDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Create Playlist")

        val layout = android.widget.LinearLayout(requireContext())
        layout.orientation = android.widget.LinearLayout.VERTICAL
        layout.setPadding(50, 40, 50, 10)

        val nameInput = EditText(requireContext())
        nameInput.hint = "Playlist name"
        layout.addView(nameInput)

        val descriptionInput = EditText(requireContext())
        descriptionInput.hint = "Description (optional)"
        layout.addView(descriptionInput)

        builder.setView(layout)

        builder.setPositiveButton("Create") { dialog, _ ->
            val name = nameInput.text.toString().trim()
            val description = descriptionInput.text.toString().trim()

            if (name.isNotEmpty()) {
                viewModel.createPlaylist(name, description.ifEmpty { null })
            } else {
                Toast.makeText(
                    requireContext(),
                    "Playlist name cannot be empty",
                    Toast.LENGTH_SHORT
                ).show()
            }
            dialog.dismiss()
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        builder.show()
    }

    private fun showDeleteDialog(playlist: com.example.beemovie.data.model.Playlist) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Playlist")
            .setMessage("Are you sure you want to delete '${playlist.name}'?")
            .setPositiveButton("Delete") { dialog, _ ->
                viewModel.deletePlaylist(playlist)
                dialog.dismiss()
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun observeViewModel() {
        viewModel.allPlaylists.observe(viewLifecycleOwner) { playlists ->
            if (playlists.isEmpty()) {
                binding.rvPlaylists.visibility = View.GONE
                binding.tvEmptyState.visibility = View.VISIBLE
            } else {
                binding.rvPlaylists.visibility = View.VISIBLE
                binding.tvEmptyState.visibility = View.GONE
                playlistAdapter.submitList(playlists)
            }
        }

        viewModel.successMessage.observe(viewLifecycleOwner) { message ->
            message?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                viewModel.clearMessages()
            }
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                viewModel.clearMessages()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

