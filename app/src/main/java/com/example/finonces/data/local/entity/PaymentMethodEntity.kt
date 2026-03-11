package com.example.finonces.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "payment_methods")
data class PaymentMethodEntity(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    val kind: PaymentKind,
    val displayName: String,
    val last4: String? = null,
    val colorHex: String? = null
) {
    val displayNameWithLast4: String
        get() = if (!last4.isNullOrEmpty()) {
            "$displayName ••••$last4"
        } else {
            displayName
        }
}
