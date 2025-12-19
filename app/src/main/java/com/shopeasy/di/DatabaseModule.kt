package com.shopeasy.di

import android.content.Context
import androidx.room.Room
import com.shopeasy.data.local.ShopEasyDatabase
import com.shopeasy.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): ShopEasyDatabase {
        return Room.databaseBuilder(
            context,
            ShopEasyDatabase::class.java,
            ShopEasyDatabase.DATABASE_NAME
        )
        .fallbackToDestructiveMigration()
        .build()
    }
    
    @Provides
    @Singleton
    fun provideProductDao(database: ShopEasyDatabase): ProductDao {
        return database.productDao()
    }
    
    @Provides
    @Singleton
    fun provideCategoryDao(database: ShopEasyDatabase): CategoryDao {
        return database.categoryDao()
    }
    
    @Provides
    @Singleton
    fun provideCartDao(database: ShopEasyDatabase): CartDao {
        return database.cartDao()
    }
    
    @Provides
    @Singleton
    fun provideOrderDao(database: ShopEasyDatabase): OrderDao {
        return database.orderDao()
    }
    
    @Provides
    @Singleton
    fun provideWishlistDao(database: ShopEasyDatabase): WishlistDao {
        return database.wishlistDao()
    }
    
    @Provides
    @Singleton
    fun provideUserDao(database: ShopEasyDatabase): UserDao {
        return database.userDao()
    }
}
