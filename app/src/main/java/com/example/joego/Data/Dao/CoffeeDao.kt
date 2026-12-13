package com.example.joego.Data.Dao


import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.example.joego.Data.Entity.Coffee
import com.example.joego.R
import kotlinx.coroutines.flow.Flow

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

    @Query(
        "UPDATE Coffee SET is_Favourite = :isFavourite WHERE id = :id"
    )
    suspend fun setFavourite(
        id: Int, isFavourite: Boolean
    )

    @Insert
    suspend fun insertAll(coffees: List<Coffee>)

    @Delete
    suspend fun delete(user: Coffee)
}

val listshop = listOf(//this is where the data is hold
    Coffee(
        id = 1,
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
//        hours = "8 am - 3pm",
        hours = "08:00-15:00",
        pictures = R.drawable.bramble_cafe,
        prices = "10$-20$",
        lat = 44.658966f,
        long = -63.5982485f,
        isFavourite = false
    ),
    Coffee(
        id = 2,
        shop = "Lucy's Hydrostone Café",
        reviews = 4.8f,
        address = "5517 Young St, Halifax, NS B3K 1Z7",
//        hours = "9am  - 6pm ",
        hours = "09:00-18:00",
        description = "Formerly Julien's Patisserie, Lucy’s Hydrostone Café continues to serve the Hydrostone community with fresh baked bread, mouthwatering pastries, and the finest brewed coffee. Under new ownership, we’re excited to uphold a legacy that has been cherished for nearly 30 years. Visit us today and experience the warmth and charm of our café",
        prices = "10$-20$",
        pictures = R.drawable.lucky,
        lat = 44.6623066f,
        long = -63.5990766f,
        isFavourite = false
    ),
    Coffee(
        id = 3,
        shop = "Cafe Byron",
        reviews = 4.5f,
        address = "2456 Agricola St, Halifax, NS B3K 4C2",
        description = "Cafe Byron is a cafe in Halifax Nova Scotia. Inspired by sunny days, coffee, community, good friends and waiting for the perfect wave",
        prices = "10$-20$",
        pictures = R.drawable.cafe_byron,
//        hours = "7 am - 4 pm",
        hours = "07:00-16:00",
        lat = 44.6535f,
        long = -63.5914f,
        isFavourite = false
    ),
    Coffee(
        id = 4,
        shop = "Sully and Porter Cafe",
        reviews = 4.7f,
        address = "2959 Oxford St, Halifax, NS B3L 2W3",
        description = "Sully and Porter is a welcoming neighbourhood bakery & cafe in the heart of West End Halifax. With the added bonus of an ice cream window.",
        prices = "10$-20$",
        pictures = R.drawable.sully_and_porter,
//        hours = "7 am - 4 pm",
        hours = "07:00-16:00",
        lat = 44.65345f,
        long = -63.60831f,
        isFavourite = false
    ),
    Coffee(
        id = 5,
        shop = "Rooms Coffee",
        reviews = 4.7f,
        address = "1237 Barrington St, Halifax, NS B3J 1Y3",
//        hours = "8am - 6 pm ",
        hours = "08:00-18:00",
        description = "A unique coffee shop combining Hi-Fi listening with a record shop. Enjoy fresh-baked goods, matcha, and a curated selection of vinyl",
        prices = "1-10$",
        pictures = R.drawable.rooms_coffee,
        lat = 44.6407f,
        long = -63.5706f,
        isFavourite = false
    ),
    Coffee(
        id = 6,
        shop = "Open Book Coffee",
        reviews = 4.9f,
        address = "3660 Strawberry Hill St, Halifax, NS",
//        hours = "8am - 6 pm ",
        hours = "08:00-18:00",
        description = "Open Book Coffee, a unique bookstore and coffee shop that specializes in Atlantic books of all genres. author readings, and book signings. We exclusively serve ...",
        prices = "10-20$",
        pictures = R.drawable.open_book,
        lat = 44.66155f,
        long = -63.620063f,
        isFavourite = false
    ),
    Coffee( // ---------------------------
        id = 7,
        shop = "Suda Table",
        reviews = 4.8f,
        address = "5520 Almon St, Halifax, NS B3K 1T3",
//        hours = "Tue-Fri 8-4\n" + "Sat & Sun 9-4",
        hours = "Tue-Fri 08:00-16:00;Sat-Sun 09:00-16:00",
        description = "Suda Table is a specialty coffee and bakery café in Halifax, Nova Scotia, serving house-made pastries, seasonal desserts, and carefully sourced espresso.",
        prices = "10-20$",
        pictures = R.drawable.suda_table,
        lat = 44.6596333f,
        long = -63.5952809f,
        isFavourite = false
    ),
    Coffee(
        id = 8,
        shop = "Angélique French Café",
        reviews = 4.6f,
        address = "6466 Quinpool Rd, Halifax, NS B3L 1A8",
//        hours = "7 am - 4pm ",
        hours = "07:00-16:00",
        description = "Angélique French Café, your Parisian escape in Halifax, Nova Scotia. Enjoy a cozy ambiance, specialty coffee, and a variety of authentic French dishes.",
        prices = "10-20$",
        pictures = R.drawable.angeliquie,
        lat = 44.6438284f,
        long = -63.6019708f,
        isFavourite = false
    ),
    Coffee(
        id = 9,
        shop = "East Cup Cafe",
        reviews = 4.6f,
        address = "1936 Robie St, Halifax, NS B3H 0C3",
//        hours = "7am - 6 pm",
        hours = "07:00-18:00",
        description = "East Cup is a coffee roastery and café … it offers a variety of signature coffee blends, single-origin beans, loose leaf teas, nuts, chocolates, and apparel.",
        prices = "10-20$",
        pictures = R.drawable.east_cup,
        lat = 44.6461592f,
        long = -63.5903409f,
        isFavourite = false
    ),
    Coffee(
        id = 10,
        shop = "Dilly Dally Coffee Cafe",
        reviews = 4.7f,
        address = "6100 Quinpool Rd, Halifax, NS B3L 1A1",
//        hours = "630pm - 7pm",
        hours = "06:30-19:00",
        description = "A quirky local cafe with excellent fresh lunch options and yummy baked goods. The Goddess Bowl was amazing! Highly recommend for lunch or coffee",
        prices = "10-20$",
        pictures = R.drawable.dilly_dally,
        lat = 44.6463503f,
        long = -63.5930738f,
        isFavourite = false
    ),
    Coffee( // -----------------------------------
        id = 11,
        shop = "Weird Harbour Espresso Bar",
        reviews = 4.8f,
        address = "1656 Barrington St, Halifax, NS B3J 0C2",
        description = "Weird Harbour is small espresso bar. Nice coffee with almond milk. Beautiful, green spot and very pet friendly. 3.25% milk and Punch buggy espresso",
        prices = "1-10$",
        pictures = R.drawable.weird_harbour,
//        hours = "Mon- Fri: 7am-5pm",
        hours = "Mon-Fri 07:00-17:00",
        lat = 44.647f,
        long = -63.5734f,
        isFavourite = false
    ),
    Coffee(
        id = 12,
        shop = "Buttercrème Cafe",
        reviews = 4.5f,
        address = "1452 Dresden Row, Halifax, NS B3J 3T5",
//        hours = "10am - 9 pm",
        hours = "10:00-21:00",
        description = "Buttercrème Cafe is a cozy and welcoming coffee shop located in Halifax, Canada, known for its delicious food and delightful atmosphere.",
        prices = "10-20$",
        pictures = R.drawable.buttercremem,
        lat = 44.6418f,
        long = -63.5775f,
        isFavourite = false
    ),
    Coffee(
        id = 13,
        shop = "LaLa's Cafe",
        reviews = 4.7f,
        address = "1065 A Barrington St, Halifax, NS B3H 0B7",
//        hours = "9am - 9pm",
        hours = "09:00-21:00",
        description = "Step into a sanctuary where coffee meets comfort. We curate every bean and bake every pastry with the intention of slowing down the world around you. Order Now",
        prices = "10-20$",
        pictures = R.drawable.lala,
        lat = 44.637333f,
        long = -63.56916f,
        isFavourite = false
    ),
    Coffee(
        id = 14,
        shop = "Wired Monk",
        reviews = 4.5f,
        address = "5147 Morris St, Halifax, NS B3J 1B1",
        description = "We are Wired Monk, where passion for coffee meets craftsmanship, delivering Canadian artisan-roasted perfection in every bean since 1998.",
        pictures = R.drawable.wire_monk,
        prices = "10-20$",
//        hours = "5 am - 5pm",
        hours = "05:00-17:00",
        lat = 44.6422334f,
        long = -63.5699806f,
        isFavourite = false
    ),
    Coffee(
        id = 15,
        shop = "Java Blend Coffee Roasters",
        reviews = 4.7f,
        address = "6027 North St, Halifax, NS B3K 1N9",
//        hours = "6am - 6pm",
        hours = "06:00-18:00",
        description = "Java Blend Coffee is a small, locally owned roaster … light and fruity blends or full-bodied, bold roasts, Made with real fruit! Specialty coffee roasting",
        prices = "1-10$",
        pictures = R.drawable.java_blend_coffee,
        lat = 44.6543961f,
        long = -63.5954552f,
        isFavourite = false
    ),
    Coffee(
        id = 16,
        shop = "The Bread Lounge Bakery",
        reviews = 4.5f,
        address = "5880 Demone St, Halifax, NS B3K 1X9",
//        hours = "7am - 6pm",
        hours = "07:00-18:00",
        description = "The Bread Lounge Bakery & Cafe has kept Halifax well fed with fresh bread, pastries, cakes and sandwiches.",
        prices = "1-20$",
        pictures = R.drawable.bread_lounge,
        lat = 44.6594379f,
        long = -63.6012981f,
        isFavourite = false
    )
)//trying to commit it

