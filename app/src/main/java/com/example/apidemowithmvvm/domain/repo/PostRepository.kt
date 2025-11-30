package com.example.apidemowithmvvm.domain.repo

import com.example.apidemowithmvvm.domain.model.Post

interface PostRepository {
    suspend fun getPosts(): List<Post>
}