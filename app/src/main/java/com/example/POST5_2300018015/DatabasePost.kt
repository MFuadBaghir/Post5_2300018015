package com.example.POST5_2300018015.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Post::class], version = 1, exportSchema = false)
abstract class DatabasePost : RoomDatabase() {
    abstract fun postDao(): PostDao

    companion object {
        @Volatile
        private var INSTANCE: DatabasePost? = null

        fun getDatabase(context: Context): DatabasePost {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabasePost::class.java,
                    "db_post"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
