package com.example.finonces.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.finonces.data.local.dao.TransactionDao
import com.example.finonces.data.local.entity.*

@Database(
    entities = [
        PaymentMethodEntity::class,
        TransactionEntity::class,
        FinanceSummaryModelEntity::class,
        FinanceCategoryTotalEntity::class,
        FinanceMerchantTotalEntity::class,
        FinanceTextItemEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
}
