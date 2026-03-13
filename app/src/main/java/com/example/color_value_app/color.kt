package com.example.color_value_app

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import javax.annotation.processing.Generated

@Entity(tableName = "colors")
data class color(

    @PrimaryKey(autoGenerate = true) val id :Int=0,
    @ColumnInfo(name= "hex_color") val hex:String,
    val name:String,
)
