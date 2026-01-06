package com.example.newsapp.ui

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.adapter.PostAdapter
import com.example.newsapp.databinding.ActivityMainBinding
import com.example.newsapp.viewmodel.PostViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: PostViewModel by viewModels()
    private lateinit var adapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = PostAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeViewModel() {

        viewModel.loading.observe(this) { isLoading ->
            binding.progressBar.visibility =
                if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.posts.observe(this) { posts ->
            if (posts.isNullOrEmpty()) {
                binding.errorText.visibility = View.VISIBLE
                binding.errorText.text = "No data available"
                binding.recyclerView.visibility = View.GONE
            } else {
                binding.errorText.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
                adapter.submitList(posts)
            }
        }

        viewModel.error.observe(this) { errorMessage ->
            if (errorMessage != null) {
                binding.errorText.visibility = View.VISIBLE
                binding.errorText.text = errorMessage
                binding.recyclerView.visibility = View.GONE
            }
        }
    }
}
