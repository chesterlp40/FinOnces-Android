package com.example.finonces.data.local.entity

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class PaymentKind {
    CASH,
    DEBIT_CARD,
    CREDIT_CARD,
    E_WALLET;

    fun getDisplayName(): String {
        return when (this) {
            CASH -> "Cash"
            DEBIT_CARD -> "Debit Card"
            CREDIT_CARD -> "Credit Card"
            E_WALLET -> "Digital Wallet"
        }
    }

    fun getIcon(): ImageVector {
        return when (this) {
            CASH -> Icons.Rounded.Payments
            DEBIT_CARD -> Icons.Rounded.CreditCard
            CREDIT_CARD -> Icons.Rounded.CreditCard
            E_WALLET -> Icons.Rounded.AccountBalanceWallet
        }
    }
}

enum class TransactionType {
    EXPENSE,
    INCOME;

    fun getDisplayName(): String {
        return when (this) {
            EXPENSE -> "Expense"
            INCOME -> "Income"
        }
    }
    
    fun getIcon(): ImageVector {
        return when (this) {
            EXPENSE -> Icons.Rounded.ArrowDownward
            INCOME -> Icons.Rounded.ArrowUpward
        }
    }
}

enum class TransactionCategory(val hexColor: String) {
    GROCERIES("#22C55E"),
    DINING("#F97316"),
    TRANSPORT("#3B82F6"),
    SHOPPING("#8B5CF6"),
    ENTERTAINMENT("#EC4899"),
    UTILITIES("#F59E0B"),
    HEALTH("#FB7185"),
    EDUCATION("#94A3B8"),
    TRAVEL("#6366F1"),
    SUBSCRIPTION("#A3E635"),
    SALARY("#16A34A"),
    FREELANCE("#B45309"),
    INVESTMENT("#0F172A"),
    REFUND("#D946EF"),
    GIFT("#F43F5E"),
    OTHER_INCOME("#64748B"),
    OTHER("#A1A1AA");

    fun getGroup(): TransactionType {
        return when (this) {
            GROCERIES, DINING, TRANSPORT, SHOPPING, ENTERTAINMENT, UTILITIES,
            HEALTH, EDUCATION, TRAVEL, SUBSCRIPTION, OTHER -> TransactionType.EXPENSE
            SALARY, FREELANCE, INVESTMENT, REFUND, GIFT, OTHER_INCOME -> TransactionType.INCOME
        }
    }
    
    fun getDisplayName(): String {
        return name.lowercase().replaceFirstChar { it.uppercase() }.replace("_", " ")
    }

    fun getIcon(): ImageVector {
        return when (this) {
            GROCERIES -> Icons.Rounded.ShoppingCart
            DINING -> Icons.Rounded.Restaurant
            TRANSPORT -> Icons.Rounded.DirectionsCar
            SHOPPING -> Icons.Rounded.ShoppingBag
            ENTERTAINMENT -> Icons.Rounded.Movie
            UTILITIES -> Icons.Rounded.Bolt
            HEALTH -> Icons.Rounded.Favorite
            EDUCATION -> Icons.Rounded.School
            TRAVEL -> Icons.Rounded.Flight
            SUBSCRIPTION -> Icons.Rounded.Repeat
            SALARY -> Icons.Rounded.Payments
            FREELANCE -> Icons.Rounded.Work
            INVESTMENT -> Icons.Rounded.ShowChart
            REFUND -> Icons.Rounded.SettingsBackupRestore
            GIFT -> Icons.Rounded.Redeem
            OTHER_INCOME -> Icons.Rounded.AddCircle
            OTHER -> Icons.Rounded.MoreHoriz
        }
    }
    
    // Cambiamos a parseColor de Compose o usamos un helper más seguro
    val color: Color get() = Color(android.graphics.Color.parseColor(hexColor))
}
