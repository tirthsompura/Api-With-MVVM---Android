package com.example.apidemowithmvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.apidemowithmvvm.data.repoimpl.PostRepositoryImpl
import com.example.apidemowithmvvm.domain.usecase.GetPostsUseCase
import com.example.apidemowithmvvm.presentation.PostScreen
import com.example.apidemowithmvvm.presentation.PostViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repo = PostRepositoryImpl()
        val useCase = GetPostsUseCase(repo)
        val viewModel = PostViewModel(useCase)

        setContent {
            PostScreen(viewModel)
        }
    }
}