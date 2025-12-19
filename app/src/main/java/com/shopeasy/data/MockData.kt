package com.shopeasy.data

import com.shopeasy.data.local.entity.CategoryEntity
import com.shopeasy.data.local.entity.ProductEntity
import com.shopeasy.presentation.components.BannerItem

object MockData {
    
    val categories = listOf(
        CategoryEntity(
            id = "electronics",
            name = "Electronics",
            icon = "📱",
            imageUrl = "https://images.unsplash.com/photo-1498049794561-7780e7231661?w=400",
            productCount = 25,
            displayOrder = 1
        ),
        CategoryEntity(
            id = "fashion",
            name = "Fashion",
            icon = "👕",
            imageUrl = "https://images.unsplash.com/photo-1445205170230-053b83016050?w=400",
            productCount = 42,
            displayOrder = 2
        ),
        CategoryEntity(
            id = "home",
            name = "Home",
            icon = "🏠",
            imageUrl = "https://images.unsplash.com/photo-1484101403633-562f891dc89a?w=400",
            productCount = 30,
            displayOrder = 3
        ),
        CategoryEntity(
            id = "beauty",
            name = "Beauty",
            icon = "💄",
            imageUrl = "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=400",
            productCount = 28,
            displayOrder = 4
        ),
        CategoryEntity(
            id = "sports",
            name = "Sports",
            icon = "⚽",
            imageUrl = "https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=400",
            productCount = 20,
            displayOrder = 5
        ),
        CategoryEntity(
            id = "books",
            name = "Books",
            icon = "📚",
            imageUrl = "https://images.unsplash.com/photo-1495446815901-a7297e633e8d?w=400",
            productCount = 35,
            displayOrder = 6
        )
    )
    
    val products = listOf(
        // Electronics
        ProductEntity(
            id = "prod_1",
            name = "iPhone 15 Pro Max",
            description = "The most powerful iPhone ever with A17 Pro chip, titanium design, and advanced camera system.",
            price = 159900.0,
            discountPrice = 149900.0,
            imageUrl = "https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=400",
            categoryId = "electronics",
            categoryName = "Electronics",
            rating = 4.8f,
            reviewCount = 2543,
            stock = 15,
            brand = "Apple",
            colors = listOf("Natural Titanium", "Blue Titanium", "White Titanium", "Black Titanium")
        ),
        ProductEntity(
            id = "prod_2",
            name = "Samsung Galaxy S24 Ultra",
            description = "Galaxy AI is here. Search like never before, Icons Icons Icons with powerful AI features.",
            price = 134999.0,
            discountPrice = 124999.0,
            imageUrl = "https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=400",
            categoryId = "electronics",
            categoryName = "Electronics",
            rating = 4.7f,
            reviewCount = 1876,
            stock = 22,
            brand = "Samsung",
            colors = listOf("Titanium Black", "Titanium Gray", "Titanium Violet")
        ),
        ProductEntity(
            id = "prod_3",
            name = "Sony WH-1000XM5 Headphones",
            description = "Industry-leading noise cancellation with exceptional sound quality and 30-hour battery.",
            price = 29990.0,
            discountPrice = 24990.0,
            imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400",
            categoryId = "electronics",
            categoryName = "Electronics",
            rating = 4.9f,
            reviewCount = 3421,
            stock = 45,
            brand = "Sony",
            colors = listOf("Black", "Silver", "Blue")
        ),
        ProductEntity(
            id = "prod_4",
            name = "MacBook Pro 16\" M3 Max",
            description = "Supercharged by M3 Max chip for unprecedented performance.",
            price = 399900.0,
            discountPrice = null,
            imageUrl = "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=400",
            categoryId = "electronics",
            categoryName = "Electronics",
            rating = 4.9f,
            reviewCount = 892,
            stock = 8,
            brand = "Apple"
        ),
        ProductEntity(
            id = "prod_5",
            name = "Apple Watch Series 9",
            description = "Smarter. Brighter. Mightier. With new S9 chip and Double Tap gesture.",
            price = 41900.0,
            discountPrice = 38900.0,
            imageUrl = "https://images.unsplash.com/photo-1546868871-7041f2a55e12?w=400",
            categoryId = "electronics",
            categoryName = "Electronics",
            rating = 4.6f,
            reviewCount = 1567,
            stock = 30,
            brand = "Apple",
            sizes = listOf("41mm", "45mm"),
            colors = listOf("Midnight", "Starlight", "Silver", "Red")
        ),
        
        // Fashion
        ProductEntity(
            id = "prod_6",
            name = "Nike Air Jordan 1 Retro High",
            description = "The shoe that started it all. Iconic style meets premium comfort.",
            price = 16995.0,
            discountPrice = 13995.0,
            imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400",
            categoryId = "fashion",
            categoryName = "Fashion",
            rating = 4.8f,
            reviewCount = 4521,
            stock = 50,
            brand = "Nike",
            sizes = listOf("UK 6", "UK 7", "UK 8", "UK 9", "UK 10", "UK 11"),
            colors = listOf("Chicago", "Royal Blue", "Shadow", "Obsidian")
        ),
        ProductEntity(
            id = "prod_7",
            name = "Levi's 501 Original Fit Jeans",
            description = "The original blue jean since 1873. Straight fit through hip, thigh, and leg.",
            price = 4999.0,
            discountPrice = 3499.0,
            imageUrl = "https://images.unsplash.com/photo-1542272604-787c3835535d?w=400",
            categoryId = "fashion",
            categoryName = "Fashion",
            rating = 4.5f,
            reviewCount = 2876,
            stock = 100,
            brand = "Levi's",
            sizes = listOf("28", "30", "32", "34", "36", "38"),
            colors = listOf("Dark Indigo", "Light Wash", "Black")
        ),
        ProductEntity(
            id = "prod_8",
            name = "Ray-Ban Aviator Classic",
            description = "Timeless style with crystal green lenses and gold-tone frame.",
            price = 15590.0,
            discountPrice = null,
            imageUrl = "https://images.unsplash.com/photo-1572635196237-14b3f281503f?w=400",
            categoryId = "fashion",
            categoryName = "Fashion",
            rating = 4.7f,
            reviewCount = 1932,
            stock = 35,
            brand = "Ray-Ban",
            colors = listOf("Gold/Green", "Silver/Blue", "Black/Grey")
        ),
        ProductEntity(
            id = "prod_9",
            name = "Tommy Hilfiger Polo T-Shirt",
            description = "Classic fit polo with signature flag logo. 100% cotton for everyday comfort.",
            price = 3999.0,
            discountPrice = 2799.0,
            imageUrl = "https://images.unsplash.com/photo-1576566588028-4147f3842f27?w=400",
            categoryId = "fashion",
            categoryName = "Fashion",
            rating = 4.4f,
            reviewCount = 1456,
            stock = 80,
            brand = "Tommy Hilfiger",
            sizes = listOf("S", "M", "L", "XL", "XXL"),
            colors = listOf("Navy", "White", "Red", "Sky Blue")
        ),
        
        // Home
        ProductEntity(
            id = "prod_10",
            name = "Dyson V15 Detect Cordless Vacuum",
            description = "Reveals hidden dust with laser technology. Most powerful suction of any cordless vacuum.",
            price = 62900.0,
            discountPrice = 54900.0,
            imageUrl = "https://images.unsplash.com/photo-1558317374-067fb5f30001?w=400",
            categoryId = "home",
            categoryName = "Home",
            rating = 4.8f,
            reviewCount = 876,
            stock = 12,
            brand = "Dyson"
        ),
        ProductEntity(
            id = "prod_11",
            name = "Philips Hue Starter Kit",
            description = "Smart lighting system with 3 color bulbs and bridge. Control with app or voice.",
            price = 12999.0,
            discountPrice = 9999.0,
            imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400",
            categoryId = "home",
            categoryName = "Home",
            rating = 4.6f,
            reviewCount = 2341,
            stock = 40,
            brand = "Philips"
        ),
        ProductEntity(
            id = "prod_12",
            name = "Nespresso Vertuo Next Coffee Machine",
            description = "Brew 5 cup sizes from espresso to alto with one-touch operation.",
            price = 15990.0,
            discountPrice = 12990.0,
            imageUrl = "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=400",
            categoryId = "home",
            categoryName = "Home",
            rating = 4.5f,
            reviewCount = 1654,
            stock = 25,
            brand = "Nespresso",
            colors = listOf("Chrome", "Matte Black", "White")
        ),
        
        // Beauty
        ProductEntity(
            id = "prod_13",
            name = "Charlotte Tilbury Pillow Talk Set",
            description = "Iconic makeup set with lipstick, liner, and blush in the famous Pillow Talk shade.",
            price = 8500.0,
            discountPrice = 6999.0,
            imageUrl = "https://images.unsplash.com/photo-1571781926291-c477ebfd024b?w=400",
            categoryId = "beauty",
            categoryName = "Beauty",
            rating = 4.9f,
            reviewCount = 3287,
            stock = 55,
            brand = "Charlotte Tilbury"
        ),
        ProductEntity(
            id = "prod_14",
            name = "La Mer Moisturizing Cream",
            description = "Legendary cream with cell-renewing Miracle Broth for transformed skin.",
            price = 32500.0,
            discountPrice = null,
            imageUrl = "https://images.unsplash.com/photo-1556228720-195a672e8a03?w=400",
            categoryId = "beauty",
            categoryName = "Beauty",
            rating = 4.7f,
            reviewCount = 987,
            stock = 18,
            brand = "La Mer",
            sizes = listOf("30ml", "60ml", "100ml")
        ),
        ProductEntity(
            id = "prod_15",
            name = "Dyson Airwrap Complete",
            description = "Style with air, not extreme heat. Curl, wave, smooth, and dry with one tool.",
            price = 45900.0,
            discountPrice = 39900.0,
            imageUrl = "https://images.unsplash.com/photo-1522338140262-f46f5913618a?w=400",
            categoryId = "beauty",
            categoryName = "Beauty",
            rating = 4.8f,
            reviewCount = 2156,
            stock = 20,
            brand = "Dyson"
        ),
        
        // Sports
        ProductEntity(
            id = "prod_16",
            name = "Adidas Ultraboost 23 Running Shoes",
            description = "Incredible energy return with Linear Energy Push technology.",
            price = 16999.0,
            discountPrice = 13999.0,
            imageUrl = "https://images.unsplash.com/photo-1460353581641-37baddab0fa2?w=400",
            categoryId = "sports",
            categoryName = "Sports",
            rating = 4.7f,
            reviewCount = 3456,
            stock = 60,
            brand = "Adidas",
            sizes = listOf("UK 6", "UK 7", "UK 8", "UK 9", "UK 10", "UK 11"),
            colors = listOf("Core Black", "Cloud White", "Solar Red")
        ),
        ProductEntity(
            id = "prod_17",
            name = "Fitbit Charge 6 Fitness Tracker",
            description = "Advanced health & fitness tracker with built-in GPS and heart rate monitoring.",
            price = 14999.0,
            discountPrice = 12499.0,
            imageUrl = "https://images.unsplash.com/photo-1575311373937-040b8e1fd5b6?w=400",
            categoryId = "sports",
            categoryName = "Sports",
            rating = 4.5f,
            reviewCount = 1876,
            stock = 45,
            brand = "Fitbit",
            colors = listOf("Black", "Coral", "Blue")
        )
    )
    
    val banners = listOf(
        BannerItem(
            id = "banner_1",
            imageUrl = "https://images.unsplash.com/photo-1607082348824-0a96f2a4b9da?w=800",
            title = "Summer Sale",
            subtitle = "Up to 50% off"
        ),
        BannerItem(
            id = "banner_2",
            imageUrl = "https://images.unsplash.com/photo-1441986300917-64674bd600d8?w=800",
            title = "New Arrivals",
            subtitle = "Shop the latest trends"
        ),
        BannerItem(
            id = "banner_3",
            imageUrl = "https://images.unsplash.com/photo-1483985988355-763728e1935b?w=800",
            title = "Fashion Week",
            subtitle = "Exclusive collections"
        )
    )
}
