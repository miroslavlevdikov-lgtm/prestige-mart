package com.prestigemart.app.data.repository

import com.prestigemart.app.R
import com.prestigemart.app.data.model.Product
import com.prestigemart.app.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class PSTMProductRepository {
    val products = listOf(
        // SPORTS_APPAREL
        Product(
            id = 1,
            title = "Men's Running T-Shirt",
            description = "Lightweight and breathable, perfect for daily runs. Made from moisture-wicking fabric to keep you dry. Designed for comfort and freedom of movement.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 25.99,
            imageRes = R.drawable.mens_running_t_shirt
        ),
        Product(
            id = 2,
            title = "Women's Yoga Leggings",
            description = "Stretchable and soft material ensures flexibility during yoga sessions. High-waist design for added support. Available in multiple colors.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 32.50,
            imageRes = R.drawable.womens_yoga_leggings
        ),
        Product(
            id = 3,
            title = "Training Hoodie",
            description = "Comfortable and warm hoodie for outdoor workouts. Features a front pocket and adjustable hood. Durable fabric suitable for all seasons.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 45.00,
            imageRes = R.drawable.training_hoodie
        ),
        Product(
            id = 4,
            title = "Compression Shorts",
            description = "Provides muscle support during high-intensity exercises. Reduces fatigue and enhances performance. Breathable material ensures comfort.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 28.75,
            imageRes = R.drawable.compression_shorts
        ),

        // FOOTWEAR
        Product(
            id = 5,
            title = "Men's Running Sneakers",
            description = "Lightweight shoes with cushioned soles for optimal running performance. Breathable mesh keeps feet cool. Perfect for long-distance runs.",
            category = ProductCategory.FOOTWEAR,
            price = 60.99,
            imageRes = R.drawable.mens_running_sneakers
        ),
        Product(
            id = 6,
            title = "Women's Trail Shoes",
            description = "Durable shoes for rugged terrain. Excellent grip on wet and uneven surfaces. Comfortable padding reduces foot strain.",
            category = ProductCategory.FOOTWEAR,
            price = 72.00,
            imageRes = R.drawable.womens_trail_shoes
        ),
        Product(
            id = 7,
            title = "Indoor Court Sneakers",
            description = "Non-marking soles ideal for indoor sports. Lightweight design allows quick movements. Breathable fabric keeps feet dry.",
            category = ProductCategory.FOOTWEAR,
            price = 55.50,
            imageRes = R.drawable.indoor_court_sneakers
        ),
        Product(
            id = 8,
            title = "Hiking Boots",
            description = "Sturdy and waterproof boots for long hikes. Provides excellent ankle support. Designed to handle tough trails.",
            category = ProductCategory.FOOTWEAR,
            price = 85.99,
            imageRes = R.drawable.hiking_boots
        ),

        // FITNESS_EQUIPMENT
        Product(
            id = 9,
            title = "Adjustable Dumbbells",
            description = "Easily adjustable weights for home workouts. Compact design saves space. Perfect for strength training exercises.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 120.00,
            imageRes = R.drawable.adjustable_dumbbells
        ),
        Product(
            id = 10,
            title = "Yoga Mat",
            description = "Non-slip surface ensures safe yoga practice. Comfortable cushioning protects joints. Lightweight and portable for easy transport.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 22.50,
            imageRes = R.drawable.yoga_mat
        ),
        Product(
            id = 11,
            title = "Resistance Bands Set",
            description = "Multiple resistance levels for versatile workouts. Compact and easy to store. Suitable for strength and flexibility training.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 18.99,
            imageRes = R.drawable.resistance_bands_set
        ),
        Product(
            id = 12,
            title = "Exercise Ball",
            description = "Enhances core strength and stability. Durable anti-burst material. Ideal for stretching and rehabilitation exercises.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 34.75,
            imageRes = R.drawable.exercise_ball
        ),

        // OUTDOOR_ADVENTURE
        Product(
            id = 13,
            title = "Hiking Backpack",
            description = "Lightweight and spacious backpack for outdoor adventures. Multiple compartments for organized storage. Padded straps ensure comfort during long hikes.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 65.99,
            imageRes = R.drawable.hiking_backpack
        ),
        Product(
            id = 14,
            title = "Camping Tent",
            description = "Easy to set up and durable tent for 2-3 people. Waterproof material keeps you dry in rain. Compact design for convenient transport.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 110.00,
            imageRes = R.drawable.camping_tent
        ),
        Product(
            id = 15,
            title = "Sports Watch",
            description = "Tracks steps, heart rate, and distance. Water-resistant and durable. Ideal for running, hiking, and outdoor activities.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 95.50,
            imageRes = R.drawable.sports_watch
        ),
        Product(
            id = 16,
            title = "Climbing Harness",
            description = "Provides safety and comfort for rock climbing. Adjustable straps fit multiple body types. Durable materials ensure reliability on climbs.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 75.25,
            imageRes = R.drawable.climbing_harness
        )
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}