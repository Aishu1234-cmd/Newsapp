package com.example.newsapp.network

import com.example.newsapp.data.Post

import retrofit2.http.GET

interface ApiService {

    @GET("posts")
    suspend fun getPosts(): List<Post>
}
