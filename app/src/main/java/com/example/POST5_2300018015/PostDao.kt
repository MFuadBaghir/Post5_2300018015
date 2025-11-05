package com.example.POST5_2300018015.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface PostDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(post: Post)

    @Update
    fun update(post: Post)

    @Delete
    fun delete(post: Post)

    @Query("SELECT * FROM post ORDER BY id DESC")
    fun getAllPosts(): LiveData<List<Post>>
}
