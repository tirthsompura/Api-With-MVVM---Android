package com.example.apidemowithmvvm.data.repoimpl

import com.example.apidemowithmvvm.domain.model.Post
import com.example.apidemowithmvvm.domain.repo.PostRepository
import com.example.apidemowithmvvm.data.remote.ApiClient

class PostRepositoryImpl : PostRepository {

    override suspend fun getPosts(): List<Post> {
        return ApiClient.api.getPosts()
    }
}