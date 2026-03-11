package com.example.finonces.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "finance_summaries")
data class FinanceSummaryModelEntity(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    val createdAt: Long = System.currentTimeMillis(),
    val startDate: Long,
    val endDate: Long,
    val totalSpent: Double,
    val highlight: String,
    val overview: String
)

@Entity(
    tableName = "finance_category_totals",
    foreignKeys = [
        ForeignKey(
            entity = FinanceSummaryModelEntity::class,
            parentColumns = ["id"],
            childColumns = ["summaryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("summaryId")]
)
data class FinanceCategoryTotalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoryRaw: String,
    val amount: Double,
    val summaryId: UUID,
    val isFlagged: Boolean = false // Para diferenciar totalsByCategory de flaggedCategories
)

@Entity(
    tableName = "finance_merchant_totals",
    foreignKeys = [
        ForeignKey(
            entity = FinanceSummaryModelEntity::class,
            parentColumns = ["id"],
            childColumns = ["summaryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("summaryId")]
)
data class FinanceMerchantTotalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val merchant: String,
    val amount: Double,
    val summaryId: UUID
)

@Entity(
    tableName = "finance_text_items",
    foreignKeys = [
        ForeignKey(
            entity = FinanceSummaryModelEntity::class,
            parentColumns = ["id"],
            childColumns = ["summaryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("summaryId")]
)
data class FinanceTextItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    val summaryId: UUID,
    val type: TextItemType
)

enum class TextItemType {
    KEY_INSIGHT,
    RECOMMENDATION
}
