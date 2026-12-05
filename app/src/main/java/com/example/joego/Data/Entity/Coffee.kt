package com.example.joego.Data.Entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey


@Entity//set up for the table
data class Coffee(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "shop") val shop: String,
    @ColumnInfo(name = "reviews") val reviews: Float,
    @ColumnInfo(name = "description") val description: String,
    @ColumnInfo(name = "address") val address: String,
    @ColumnInfo(name = "hours") val hours: String,
    @ColumnInfo(name = "pictures") val pictures: Int,
    @ColumnInfo(name = "prices") val prices: String,
    @ColumnInfo(name = "lat") val lat: Float,
    @ColumnInfo(name = "long") val long: Float,
    @ColumnInfo(name = "is_Favourite") val isFavourite: Boolean,

)