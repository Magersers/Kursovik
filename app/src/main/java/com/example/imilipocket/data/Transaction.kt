package com.example.imilipocket.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class Transaction(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val amount: Double,
    val category: String,
    val type: Type,
    val date: Long = System.currentTimeMillis()
) : Parcelable {
    enum class Type {
        INCOME, EXPENSE
    }

    companion object {
        const val CATEGORY_FOOD = "Еда"
        const val CATEGORY_TRANSPORT = "Транспорт"
        const val CATEGORY_BILLS = "Счета"
        const val CATEGORY_ENTERTAINMENT = "Развлечения"
        const val CATEGORY_OTHER = "Прочее"

        val DEFAULT_CATEGORIES = listOf(
            CATEGORY_FOOD,
            CATEGORY_TRANSPORT,
            CATEGORY_BILLS,
            CATEGORY_ENTERTAINMENT,
            CATEGORY_OTHER
        )
    }
} 