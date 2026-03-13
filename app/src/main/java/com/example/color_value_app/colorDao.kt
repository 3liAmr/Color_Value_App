package com.example.color_value_app

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface colorDao {
    @Query("select * from colors")
    fun getAll(): LiveData<List<color>>

    @Query("select * from colors where name = :name")
    fun getColorByname(name:String): LiveData<color>

    @Query("select * from colors where hex_color = :hex")
    fun getColorByhex(hex:String): LiveData<color>


    @Insert
    fun insert(color:color)

    @Update
    fun update(color:color)

    @Delete
    fun delete(color:color)
}