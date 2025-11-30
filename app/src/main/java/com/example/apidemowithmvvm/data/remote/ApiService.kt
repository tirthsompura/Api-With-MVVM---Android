package com.example.apidemowithmvvm.data.remote

import com.example.apidemowithmvvm.domain.model.Post
import retrofit2.http.GET

interface ApiService {

    @GET("/posts")
    suspend fun getPosts(): List<Post>
}