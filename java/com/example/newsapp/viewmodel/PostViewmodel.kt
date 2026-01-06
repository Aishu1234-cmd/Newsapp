package com.example.newsapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.data.Post
import com.example.newsapp.repository.PostRepository
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    private val repository = PostRepository()

    private val _posts = MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> = _posts

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init {
        fetchPosts()
    }

    fun fetchPosts() {
        _loading.value = true
        _error.value = null

        viewModelScope.launch {
            val result = repository.getPosts()
            _loading.value = false

            result
                .onSuccess { data ->
                    _posts.value = data
                }
                .onFailure { exception ->
                    _error.value = exception.message ?: "Unknown error"
                }
        }
    }
}
