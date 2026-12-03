package com.example.dapurkos.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import java.text.NumberFormat
import java.util.Locale

data class Recipe(
    val id: String,
    val title: String,
    val category: String,
    val tags: List<String>,
    val price: Int,
    val time: String,
    val tool: String,
    val emoji: String,
    val bgTone: Color,
    val pantryKeys: List<String>,
    val ingredients: List<String>,
    val steps: List<String>,
    val tips: String
)

data class ShoppingItem(
    val id: Long,
    val name: String,
    val price: Int,
    val checked: Boolean = false
)

data class CategoryItem(
    val id: String,
    val label: String,
    val icon: ImageVector
)

data class PantryIngredient(
    val name: String,
    val emoji: String
)

fun formatRupiah(amount: Int): String {
    val formatter = NumberFormat.getNumberInstance(Locale("id", "ID"))
    return "Rp ${formatter.format(amount)}"
}
