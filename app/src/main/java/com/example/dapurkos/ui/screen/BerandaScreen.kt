package com.example.dapurkos.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dapurkos.data.CATEGORIES_DATA
import com.example.dapurkos.data.RECIPES_DATA
import com.example.dapurkos.model.Recipe
import com.example.dapurkos.model.formatRupiah
import com.example.dapurkos.theme.*
import com.example.dapurkos.ui.component.RecipeCard

@Composable
fun BerandaScreen(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    selectedCategory: String,
    onCategorySelect: (String) -> Unit,
    maxBudget: Int,
    selectedTool: String,
    favoriteIds: List<String>,
    onToggleFavorite: (String) -> Unit,
    onOpenRecipe: (Recipe) -> Unit,
    onNavigateToPantry: () -> Unit,
    onResetFilters: () -> Unit
) {
    val filteredRecipes = remember(searchQuery, selectedCategory, maxBudget, selectedTool) {
        RECIPES_DATA.filter { r ->
            val matchesQuery = searchQuery.isBlank() ||
                    r.title.contains(searchQuery, ignoreCase = true) ||
                    r.tool.contains(searchQuery, ignoreCase = true) ||
                    r.ingredients.any { it.contains(searchQuery, ignoreCase = true) }

            val matchesCategory = when (selectedCategory) {
                "Semua" -> true
                "Hemat" -> r.price <= 10000 || r.tags.contains("Hemat")
                else -> r.tags.contains(selectedCategory) || r.category == selectedCategory
            }

            val matchesBudget = maxBudget >= 25000 || r.price <= maxBudget
            val matchesTool = selectedTool == "Semua" || r.tool == selectedTool

            matchesQuery && matchesCategory && matchesBudget && matchesTool
        }
    }

    val isAnyFilterActive = selectedCategory != "Semua" || maxBudget < 25000 || selectedTool != "Semua" || searchQuery.isNotBlank()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Hero Banner Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Brush.linearGradient(listOf(KosGreen, KosGreenDark)))
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        color = Color.White.copy(alpha = 0.15f),
                        shape = CircleShape
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = Color(0xFFFDE68A),
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Masak Hemat di Kos",
                                color = Color(0xFFFDE68A),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Text(
                        text = "Mau masak apa hari ini, Anak Kos?",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = 28.sp
                    )

                    Text(
                        text = "Temukan resep praktis sesuai budget & alat masak seadanya. Lebih sehat, lebih hemat dari jajan!",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    )

                    // Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = {
                            Text(
                                "Cari resep... misal: telur, rice cooker",
                                fontSize = 13.sp,
                                color = KosMuted
                            )
                        },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = KosMuted)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Filled.Close, contentDescription = "Hapus", tint = KosMuted)
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = KosOrange,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // CTA Button Cari dari Bahan
                    Button(
                        onClick = onNavigateToPantry,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = KosOrange),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(Icons.Filled.AutoFixHigh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Cari dari Bahan di Kos",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }

        // Kategori Spesial
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Kategori Spesial Anak Kos",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = KosDark
                    )
                    if (isAnyFilterActive) {
                        Text(
                            text = "Reset Filter",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = KosOrange,
                            modifier = Modifier.clickable { onResetFilters() }
                        )
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(CATEGORIES_DATA) { cat ->
                        val isSelected = selectedCategory == cat.id
                        Surface(
                            onClick = { onCategorySelect(cat.id) },
                            shape = RoundedCornerShape(16.dp),
                            color = if (isSelected) KosOrange else Color.White,
                            border = BorderStroke(1.dp, if (isSelected) KosOrange else KosBorder)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            ) {
                                Icon(
                                    imageVector = cat.icon,
                                    contentDescription = null,
                                    tint = if (isSelected) Color.White else KosDark,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = cat.label,
                                    color = if (isSelected) Color.White else KosDark,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        // Active Filter Summary Banner
        if (maxBudget < 25000 || selectedTool != "Semua") {
            item {
                Surface(
                    color = KosOrangeLight,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, KosOrange.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Icon(
                            Icons.Filled.FilterAlt,
                            contentDescription = null,
                            tint = KosOrange,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        val infoList = buildList {
                            if (maxBudget < 25000) add("Maks ${formatRupiah(maxBudget)}")
                            if (selectedTool != "Semua") add("Alat: $selectedTool")
                        }
                        Text(
                            text = "Filter Aktif: ${infoList.joinToString(" • ")}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = KosDark
                        )
                    }
                }
            }
        }

        // Section Header
        item {
            Column {
                Text(
                    text = "Rekomendasi Untukmu",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = KosDark
                )
                Text(
                    text = "Menampilkan ${filteredRecipes.size} resep praktis untuk anak kos",
                    fontSize = 12.sp,
                    color = KosMuted
                )
            }
        }

        // Recipe List or Empty State
        if (filteredRecipes.isEmpty()) {
            item {
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, KosBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(32.dp)
                    ) {
                        Text("🍳", fontSize = 42.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Resep tidak ditemukan", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(
                            "Coba ubah kata kunci pencarian atau longgarkan filter budget dan alat masakmu.",
                            fontSize = 13.sp,
                            color = KosMuted,
                            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                        )
                        Button(
                            onClick = onResetFilters,
                            colors = ButtonDefaults.buttonColors(containerColor = KosGreen),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Tampilkan Semua Resep", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        } else {
            items(filteredRecipes, key = { it.id }) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    isFavorite = favoriteIds.contains(recipe.id),
                    onToggleFavorite = { onToggleFavorite(recipe.id) },
                    onClick = { onOpenRecipe(recipe) }
                )
            }
        }
    }
}
