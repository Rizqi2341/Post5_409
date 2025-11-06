package com.pmob.Post5_409

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface PostDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(post: Post)

    @Update
    suspend fun update(post: Post)

    @Delete
    suspend fun delete(post: Post)

    @Query("SELECT * from posts ORDER BY id DESC")
    fun getAllPosts(): LiveData<List<Post>>
}