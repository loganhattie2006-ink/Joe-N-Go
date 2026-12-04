package com.example.joego.Data.Dao

import android.graphics.drawable.Drawable
import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import com.example.joego.Data.Entity.Coffee
import com.example.joego.R

@Dao
interface CoffeeDao {
    @Query("SELECT * FROM coffee")
    suspend fun getAll(): List<Coffee>

    @Query("SELECT * FROM coffee WHERE id IN (:coffeeid)")
    suspend fun loadAllByIds(coffeeid: IntArray): List<Coffee>

    @Query(
        """
        SELECT * FROM Coffee
        WHERE shop = :shop
        """
    )
    suspend fun findByName(shop: String): Coffee

    @Insert
    suspend fun insertAll(coffees: List<Coffee>)

    @Delete
    suspend fun delete(user: Coffee)
}

val listshop = listOf(//this is where the data is hold
    Coffee(
        shop = "Bramble Cafe",
        reviews = 4.8f,
        description = "Welcome to Bramble Cafe! We're so happy you're here.\n" +
                "\n" +
                "From coffee and espresso to baked goods and a customer favourite, our breakfast sandwich,\n" +
                "we hope you can taste the passion that we put into every step. If we can make it here, we will!\n" +
                "\n" +
                "We love what we do and we'd love to share it with you soon!\n" +
                "\n" +
                "~ Miles, Jen, and our beloved team ~",
        address = "2851 Agricola St, Halifax, NS B3K 4E7",
        hours = "8 am - 3pm",
        pictures = R.drawable.BrambleCafe,
        prices = "10$-20$",
        lat = 44.658966f,
        long = -63.5982485f,
        isFavourite = false
    ),
    Coffee(
        shop = "Lucy's Hydrostone Café",
        reviews = 4.8f,
        address = "5517 Young St, Halifax, NS B3K 1Z7",
        hours = "9am  - 6pm mon- fri weekends - 8 am - 9 pm",
        lat = 44.6623066f,
        long = -63.5990766f,
        isFavourite = false
    ),
    Coffee(
        shop = "Cafe Byron",
        reviews = 4.5f,
        address = "2456 Agricola St, Halifax, NS B3K 4C2",
        description = "Cafe Byron is a cafe in Halifax Nova Scotia. Inspired by sunny days, coffee, community, good friends and waiting for the perfect wave",
        prices = "10$-20$",
        pictures = R.drawable.bryonCafe,
        hours = "7 am - 4 pm",
        lat = 44.6535f,
        long = -63.5914f,
        isFavourite = false
    ),
    Coffee(
        shop = "Sully and Porter Cafe",
        reviews = 4.7f,
        address = "2959 Oxford St, Halifax, NS B3L 2W3",
        hours = "7 am - 4 pm",
        lat = 44.65345f,
        long = -63.60831f,
        isFavourite = false
    ),
    Coffee(
        shop = "Rooms Coffee",
        reviews = 4.7f,
        address = "1237 Barrington St, Halifax, NS B3J 1Y3",
        hours = "8am - 6 pm ",
        lat = 44.6407f,
        long = -63.5706f,
        isFavourite = false
    ),
    Coffee(
        shop = "Open Book Coffee",
        reviews = 4.9f,
        address = "3660 Strawberry Hill St, Halifax, NS",
        hours = "8am - 6 pm ",
        lat = 44.66155f,
        long = -63.620063f,
        isFavourite = false
    ),
    Coffee(
        shop = "Suda Table",
        reviews = 4.8f,
        address = "5520 Almon St, Halifax, NS B3K 1T3",
        hours = "Tue-Fri 8-4\n" +
                "Sat & Sun 9-4",
        lat = 44.6596333f,
        long = -63.5952809f,
        isFavourite = false
    ),
    Coffee(
        shop = "Angélique French Café",
        reviews = 4.6f,
        address = "6466 Quinpool Rd, Halifax, NS B3L 1A8",
        hours = "7 am - 4pm ",
        lat = 44.6438284f,
        long = -63.6019708f,
        isFavourite = false
    ),
    Coffee(
        shop = "East Cup Cafe",
        reviews = 4.6f,
        address = "1936 Robie St, Halifax, NS B3H 0C3",
        hours = "mon-fri: 7am - 6 pm",
        lat = 44.6461592f,
        long = -63.5903409f,
        isFavourite = false
    ),
    Coffee(
        shop = "Dilly Dally Coffee Cafe",
        reviews = 4.7f,
        address = "6100 Quinpool Rd, Halifax, NS B3L 1A1",
        hours = "6/30/2026 7:00:00",
        lat = 44.6463503f,
        long = -63.5930738f,
        isFavourite = false
    ),
    Coffee(
        shop = "Weird Harbour Espresso Bar",
        reviews = 4.8f,
        address = "1656 Barrington St, Halifax, NS B3J 0C2",
        hours = "Mon- Fri: 7am-5pm",
        lat = 44.647f,
        long = -63.5734f,
        isFavourite = false
    ),
    Coffee(
        shop = "Buttercrème Cafe",
        reviews = 4.5f,
        address = "1452 Dresden Row, Halifax, NS B3J 3T5",
        hours = "10am - 9 pm",
        lat = 44.6418f,
        long = -63.5775f,
        isFavourite = false
    ),
    Coffee(
        shop = "LaLa's Cafe",
        reviews = 4.7f,
        address = "1065 A Barrington St, Halifax, NS B3H 0B7",
        hours = "9am - 9pm",
        lat = 44.6418f,
        long = -63.5775f,
        isFavourite = false
    ),
    Coffee(
        shop = "Wired Monk",
        reviews = 4.5f,
        address = "5147 Morris St, Halifax, NS B3J 1B1",
        hours = "5 am - 5pm",
        lat = 44.6422334f,
        long = -63.5699806f,
        isFavourite = false
    ),
    Coffee(
        shop = "Java Blend Coffee Roasters",
        reviews = 4.7f,
        address = "6027 North St, Halifax, NS B3K 1N9",
        hours = "6am - 6pm",
        lat = 44.6543961f,
        long = -63.5954552f,
        isFavourite = false
    ),
    Coffee(
        shop = "The Bread Lounge Bakery",
        reviews = 4.5f,
        address = "5880 Demone St, Halifax, NS B3K 1X9",
        hours = "7am - 6pm",
        lat = 44.6594379f,
        long = -63.6012981f,
        isFavourite = false
    )
)//trying to commit it

