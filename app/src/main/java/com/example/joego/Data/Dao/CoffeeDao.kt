package com.example.joego.Data.Dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import com.example.joego.Data.Entity.Coffee

@Dao
interface CoffeeDao {
    @Query("SELECT * FROM coffee")
    suspend fun getAll(): List<Coffee>

    @Query("SELECT * FROM coffee WHERE id IN (:coffeeid)")
    suspend fun loadAllByIds(coffeeid: IntArray): List<Coffee>

    @Query(
        """
        SELECT * FROM Coffee
        WHERE shop  = :shop
        """
    )
    suspend fun findByName(shop: String): Coffee

    @Insert
    suspend fun insertAll(vararg users: Coffee)

    @Delete
    suspend fun delete(user: Coffee)
}

