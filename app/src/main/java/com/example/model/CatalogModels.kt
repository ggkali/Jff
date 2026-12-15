package com.example.model

import java.text.NumberFormat
import java.util.Locale

data class Category(
    val value: String,
    val label: String
)

data class Product(
    val id: String,
    val title: String,
    val category: String,
    val price: String,
    val desc: String,
    val images: List<String>,
    val waMessage: String
)

data class GamePortal(
    val title: String,
    val image: String,
    val url: String
)

data class CartItem(
    val id: String,
    val title: String,
    val price: String,
    val image: String,
    val qty: Int
)

enum class ThemePreference {
    SYSTEM,
    LIGHT,
    DARK
}

fun parseRupiah(priceStr: String): Long {
    val digits = priceStr.filter { it.isDigit() }
    return digits.toLongOrNull() ?: 0L
}

fun formatRupiah(amount: Long): String {
    val formatter = NumberFormat.getNumberInstance(Locale("in", "ID"))
    return "Rp ${formatter.format(amount)}"
}
