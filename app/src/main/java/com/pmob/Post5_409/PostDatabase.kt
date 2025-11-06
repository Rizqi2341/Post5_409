package com.pmob.Post5_409

import android.content.Context
import android.net.Uri
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Post::class], version = 1, exportSchema = false)
abstract class PostDatabase : RoomDatabase() {

    abstract fun postDao(): PostDao

    companion object {
        @Volatile
        private var INSTANCE: PostDatabase? = null

        fun getDatabase(context: Context): PostDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PostDatabase::class.java,
                    "post_database"
                )
                    .addCallback(DatabaseCallback(context))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(context, database.postDao())
                }
            }
        }

        private fun getUriString(context: Context, drawableId: Int): String {
            return Uri.parse(
                "android.resource://${context.packageName}/$drawableId"
            ).toString()
        }

        suspend fun populateDatabase(context: Context, postDao: PostDao) {
            postDao.insert(
                Post(
                    username = "intan_dwi",
                    caption = "Liburan ke pantai 🏖️",
                    imageUri = getUriString(context, R.drawable.ic_launcher_background), // GANTI DGN GAMBARMU
                    avatarUri = getUriString(context, R.drawable.ic_launcher_foreground) // GANTI DGN GAMBARMU
                )
            )
            postDao.insert(
                Post(
                    username = "minda_04",
                    caption = "Hari yang menyenangkan! ✨",
                    imageUri = getUriString(context, R.drawable.ic_launcher_background), // GANTI DGN GAMBARMU
                    avatarUri = getUriString(context, R.drawable.ic_launcher_foreground) // GANTI DGN GAMBARMU
                )
            )
        }
    }
}