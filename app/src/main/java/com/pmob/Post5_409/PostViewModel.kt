package com.pmob.Post5_409

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job

private val PostViewModel.viewModelScope: Job
    get() {
        TODO()
    }

class PostViewModel(application: Application) : AndroidViewModel(application) {

    private val postDao: PostDao
    val allPosts: LiveData<List<Post>>

    init {
        val database = PostDatabase.getDatabase(application)
        postDao = database.postDao()
        allPosts = postDao.getAllPosts()
    }

    fun insert(post: Post) = viewModelScope.launch {
        postDao.insert(post)
    }

    fun update(post: Post) = viewModelScope.launch {
        postDao.update(post)
    }

    fun delete(post: Post) = viewModelScope.launch {
        postDao.delete(post)
    }
}

private fun Job.launch(function: suspend (CoroutineScope) -> Unit): Job {
    TODO("Not yet implemented")
}
