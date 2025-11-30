package com.example.apidemowithmvvm.domain.usecase

import com.example.apidemowithmvvm.domain.repo.PostRepository

class GetPostsUseCase(private val repository: PostRepository) {

    suspend operator fun invoke() = repository.getPosts()
}