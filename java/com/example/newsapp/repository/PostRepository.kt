package com.example.newsapp.repository

import com.example.newsapp.data.Post
import com.example.newsapp.network.RetrofitInstance

class PostRepository {

    suspend fun getPosts(): Result<List<Post>> {
        return try {
            val response: List<Post> = RetrofitInstance.api.getPosts()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
