package com.example.dapurkos.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dapurkos.data.PANTRY_DATA
import com.example.dapurkos.data.RECIPES_DATA
import com.example.dapurkos.model.Recipe
import com.example.dapurkos.theme.*
import com.example.dapurkos.ui.component.RecipeCard

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CariBahanScreen(
    selectedIngredients: List<String>,
    onToggleIngredient: (String) -> Unit,
    onClearIngredients: () -> Unit,
    favoriteIds: List<String>,
    onToggleFavorite: (String) -> Unit,
    onOpenRecipe: (Recipe) -> Unit
) {
    val matchedRecipes = remember(selectedIngredients.toList()) {
        if (selectedIngredients.isEmpty()) emptyList()
        else {
            RECIPES_DATA.map { recipe ->
                val count = recipe.pantryKeys.count { selectedIngredients.contains(it) }
                Triple(recipe, count, recipe.pantryKeys.size)
            }
                .filter { it.second > 0 }
                .sortedByDescending { it.second }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, KosBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(KosOrangeLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.Kitchen,
                                contentDescription = null,
                                tint = KosOrange,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Punya Bahan Apa di Kos?",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 18.sp,
                                color = KosDark
                            )
                            Text(
                                text = "Pilih bahan yang tersedia di kulkas atau lemari kosmu, DapurKos akan mencarikan resep yang paling cocok!",
                                fontSize = 13.sp,
                                color = KosMuted,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "PILIH BAHAN TERSEDIA",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = KosMuted
                        )
                        if (selectedIngredients.isNotEmpty()) {
                            Text(
                                text = "Hapus Pilihan",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = KosOrange,
                                modifier = Modifier.clickable { onClearIngredients() }
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PANTRY_DATA.forEach { item ->
                            val isSelected = selectedIngredients.contains(item.name)
                            Surface(
                                onClick = { onToggleIngredient(item.name) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) KosGreen else KosCream,
                                border = BorderStroke(1.dp, if (isSelected) KosGreen else KosBorder)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                ) {
                                    Text(item.emoji, fontSize = 14.sp)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = item.name,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isSelected) Color.White else KosDark
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedIngredients.isEmpty()) "Pilih minimal 1 bahan di atas" else "Ide Resep dari Bahanmu",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = KosDark
                )
                if (selectedIngredients.isNotEmpty()) {
                    Surface(
                        color = KosGreenLight,
                        shape = CircleShape
                    ) {
                        Text(
                            text = "${matchedRecipes.size} resep cocok",
                            color = KosGreen,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        if (selectedIngredients.isEmpty()) {
            item {
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, KosBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Contoh: Pilih Telur dan Mie Instan untuk melihat resep yang langsung bisa dimasak!",
                        fontSize = 13.sp,
                        color = KosMuted,
                        modifier = Modifier.padding(24.dp)
                    )
                }
            }
        } else {
            items(matchedRecipes, key = { it.first.id }) { (recipe, matched, total) ->
                RecipeCard(
                    recipe = recipe,
                    isFavorite = favoriteIds.contains(recipe.id),
                    onToggleFavorite = { onToggleFavorite(recipe.id) },
                    onClick = { onOpenRecipe(recipe) },
                    matchLabel = "Cocok $matched/$total bahan"
                )
            }
        }
    }
}
