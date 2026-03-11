package com.example.finonces.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date
import java.util.UUID

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = PaymentMethodEntity::class,
            parentColumns = ["id"],
            childColumns = ["paymentMethodId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("paymentMethodId")]
)
data class TransactionEntity(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    val amount: Double,
    val date: Long, // Room prefiere Long para fechas
    val counterparty: String,
    val category: TransactionCategory,
    val type: TransactionType,
    val isPaid: Boolean = true,
    val note: String? = null,
    val paymentKind: PaymentKind = PaymentKind.CASH,
    val paymentMethodId: UUID?, // FK al medio de pago
    
    // Cuotas / Installments
    val isInstallmentParent: Boolean = false,
    val installmentsCount: Int? = null,
    val installmentIndex: Int? = null,
    val parentTransactionID: UUID? = null,
    val installmentGroupID: UUID? = null,
    
    // Recordatorios
    val reminderEnabled: Boolean = false,
    val reminderDaysBefore: Int = 1,
    val reminderHour: Int = 10,
    val reminderMinute: Int = 0,
    val reminderNotificationID: String? = null,
    val createdAt: Long = System.currentTimeMillis()
) {
    val isInstallmentChild: Boolean get() = installmentIndex != null
    val isPartOfInstallments: Boolean get() = isInstallmentParent || isInstallmentChild
}
