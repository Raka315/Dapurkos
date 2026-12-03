package com.example.dapurkos.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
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
import com.example.dapurkos.data.RECIPES_DATA
import com.example.dapurkos.model.Recipe
import com.example.dapurkos.theme.*
import com.example.dapurkos.ui.component.RecipeCard

@Composable
fun FavoritScreen(
    favoriteIds: List<String>,
    onToggleFavorite: (String) -> Unit,
    onOpenRecipe: (Recipe) -> Unit,
    onExploreClick: () -> Unit
) {
    val favRecipes = remember(favoriteIds.toList()) {
        RECIPES_DATA.filter { favoriteIds.contains(it.id) }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Column {
                Text(
                    text = "Resep Andalanmu",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp,
                    color = KosDark
                )
                Text(
                    text = "Kumpulan resep favorit yang bisa kamu akses kapan saja.",
                    fontSize = 13.sp,
                    color = KosMuted
                )
            }
        }

        if (favRecipes.isEmpty()) {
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
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(KosOrangeLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.Favorite,
                                contentDescription = null,
                                tint = KosOrange,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Text("Belum ada resep favorit", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(
                            "Tekan ikon hati pada resep yang kamu suka agar mudah ditemukan saat lapar melanda.",
                            fontSize = 13.sp,
                            color = KosMuted,
                            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                        )
                        Button(
                            onClick = onExploreClick,
                            colors = ButtonDefaults.buttonColors(containerColor = KosGreen),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Jelajahi Resep", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        } else {
            items(favRecipes, key = { it.id }) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    isFavorite = true,
                    onToggleFavorite = { onToggleFavorite(recipe.id) },
                    onClick = { onOpenRecipe(recipe) }
                )
            }
        }
    }
}
