package com.pmob.Post5_409

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class Post(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "username")
    val username: String,

    @ColumnInfo(name = "caption")
    val caption: String,

    @ColumnInfo(name = "image_uri")
    val imageUri: String,

    @ColumnInfo(name = "avatar_uri")
    val avatarUri: String
)