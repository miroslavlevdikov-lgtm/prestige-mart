package com.prestigemart.app.data.repository

import com.prestigemart.app.data.model.Product
import com.prestigemart.app.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class PSTMProductRepository {
    val products = listOf(
        // SPORTS_APPAREL
        Product(
            id = 1,
            title = "Pro-Dry Performance Tee",
            description = "Engineered with advanced moisture-transport technology that draws sweat away from the body instantly. The four-way stretch fabric allows unrestricted movement while the flatlock seams prevent chafing during intense sessions.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 34.95,
            imageUrl = "https://images.unsplash.com/photo-1581655353564-df123a1eb820?w=800"
        ),
        Product(
            id = 2,
            title = "Sculpt High-Rise Leggings",
            description = "Crafted from a buttery-soft compression blend that sculpts and supports without restriction. The wide waistband stays put during dynamic movement and the mesh panels deliver targeted ventilation where you need it most.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 54.99,
            imageUrl = "https://images.unsplash.com/photo-1506629082955-511b1aa562c8?w=800"
        ),
        Product(
            id = 3,
            title = "Thermal-Flex Training Hoodie",
            description = "A fusion of warmth and mobility. The brushed fleece interior insulates heat while the stretch-woven sleeves allow full range of motion. Ideal for early-morning sessions and cool-down walks alike.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 64.50,
            imageUrl = "https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=800"
        ),
        Product(
            id = 4,
            title = "Speed-Weave Athletic Shorts",
            description = "Ultralight construction featuring a dual-layer liner and 7-inch inseam for maximum aerodynamics. Reflective details enhance visibility on evening runs while the zip pocket secures your essentials.",
            category = ProductCategory.SPORTS_APPAREL,
            price = 38.00,
            imageUrl = "https://images.unsplash.com/photo-1571945153237-4929e783af4a?w=800"
        ),

        // FOOTWEAR
        Product(
            id = 5,
            title = "CloudStrike Road Runners",
            description = "A responsive foam midsole returns energy with every stride, propelling you forward on long road runs. The engineered knit upper wraps the foot in a glove-like fit with no hot spots.",
            category = ProductCategory.FOOTWEAR,
            price = 94.99,
            imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800"
        ),
        Product(
            id = 6,
            title = "TerraGrip Trail Blazers",
            description = "Multi-directional lugs carved from durable rubber grip wet rock, mud, and loose shale with equal confidence. A rock-protection plate shields the foot from sharp debris on technical trails.",
            category = ProductCategory.FOOTWEAR,
            price = 109.00,
            imageUrl = "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=800"
        ),
        Product(
            id = 7,
            title = "CourtEdge Pivot Trainers",
            description = "Non-marking herringbone outsoles deliver exceptional traction on hardwood and synthetic courts. Low-profile cushioning keeps you close to the ground for explosive lateral cuts.",
            category = ProductCategory.FOOTWEAR,
            price = 79.50,
            imageUrl = "https://images.unsplash.com/photo-1551107696-a4b0c5a0d9a2?w=800"
        ),
        Product(
            id = 8,
            title = "Summit Hiker Mid Boot",
            description = "Full-grain leather upper with waterproof membrane keeps feet dry on multi-day expeditions. The deep heel cup and torsion shank provide precision ankle support on uneven terrain.",
            category = ProductCategory.FOOTWEAR,
            price = 139.95,
            imageUrl = "https://images.unsplash.com/photo-1520219306100-ec4afbdb6e52?w=800"
        ),

        // FITNESS_EQUIPMENT
        Product(
            id = 9,
            title = "IronCore Adjustable Dumbbells",
            description = "Dial-select mechanism shifts weight from 5 to 52 lbs in seconds, replacing an entire dumbbell rack. Ergonomic grips reduce wrist strain and the compact footprint suits any home gym.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 174.00,
            imageUrl = "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=800"
        ),
        Product(
            id = 10,
            title = "ZenGrip Studio Mat",
            description = "A closed-cell surface repels moisture and bacteria while the dense 6mm cushioning protects joints during floor work. Alignment lines guide proper posture in every pose.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 44.99,
            imageUrl = "https://images.unsplash.com/photo-1544367567-0f2fcb009e0b?w=800"
        ),
        Product(
            id = 11,
            title = "FlexForce Resistance Bands",
            description = "Set of five latex-free bands spanning light to heavy resistance. The textured surface prevents slipping and the door anchor system transforms any doorframe into a full-body cable station.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 27.95,
            imageUrl = "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=800"
        ),
        Product(
            id = 12,
            title = "CoreBurst Stability Ball",
            description = "Anti-burst PVC withstands loads up to 2,000 lbs while the textured surface ensures a secure grip during dynamic exercises. Use it as a desk chair to engage your core passively throughout the day.",
            category = ProductCategory.FITNESS_EQUIPMENT,
            price = 41.50,
            imageUrl = "https://images.unsplash.com/photo-1583454110551-21f2fa2afe61?w=800"
        ),

        // OUTDOOR_ADVENTURE
        Product(
            id = 13,
            title = "TrailHaul 45L Daypack",
            description = "An internal frame distributes load evenly across the hips and shoulders on long approaches. Separate sleeping bag compartment, hydration sleeve, and trekking pole loops make it the ideal adventure companion.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 89.99,
            imageUrl = "https://images.unsplash.com/photo-1622260614153-03223fb72052?w=800"
        ),
        Product(
            id = 14,
            title = "AlpineDome 3-Season Tent",
            description = "Geodesic pole structure sheds wind and snow with ease while the single-pull vestibule system lets you seal out the elements in seconds. Stakes out in under four minutes solo.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 189.00,
            imageUrl = "https://images.unsplash.com/photo-1478131143081-80f7f84ca84d?w=800"
        ),
        Product(
            id = 15,
            title = "VertexPulse GPS Watch",
            description = "Multi-band GPS locks position within two meters in dense forest. Continuous heart-rate and SpO₂ tracking, seven-day battery life, and military-grade shock resistance keep you data-driven on any expedition.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 199.00,
            imageUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=800"
        ),
        Product(
            id = 16,
            title = "ApexLine Sport Harness",
            description = "Thermo-formed foam waist belt and leg loops mold to your body's contours over time for a custom fit. Gear loops and ice clipper slots position your rack exactly where you need it.",
            category = ProductCategory.OUTDOOR_ADVENTURE,
            price = 98.50,
            imageUrl = "https://images.unsplash.com/photo-1551632811-561732d1e306?w=800"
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
