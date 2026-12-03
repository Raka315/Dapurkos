package com.example.dapurkos.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dapurkos.model.Recipe
import com.example.dapurkos.model.formatRupiah
import com.example.dapurkos.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailBottomSheet(
    recipe: Recipe,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onAddIngredientsToShopping: () -> Unit,
    onDismiss: () -> Unit
) {
    val checkedIngredients = remember(recipe.id) {
        mutableStateListOf(*Array(recipe.ingredients.size) { false })
    }
    val checkedSteps = remember(recipe.id) {
        mutableStateListOf(*Array(recipe.steps.size) { false })
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            // Header Banner
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(recipe.bgTone)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Surface(
                            color = Color.White,
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(recipe.emoji, fontSize = 36.sp)
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = recipe.tags.joinToString(" • "),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = KosOrange
                            )
                            Text(
                                text = recipe.title,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = KosDark
                            )
                        }
                    }

                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White)
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorit",
                            tint = if (isFavorite) KosOrange else KosMuted
                        )
                    }
                }

                // Quick Stats Bar
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    StatBox("Estimasi Biaya", formatRupiah(recipe.price), KosGreen, Modifier.weight(1f))
                    StatBox("Waktu Masak", recipe.time, KosDark, Modifier.weight(1f))
                    StatBox("Alat Utama", recipe.tool, KosOrange, Modifier.weight(1f))
                }
            }

            // Content Body
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Ingredients Section
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "1. Bahan Sedikit & Praktis",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp,
                            color = KosDark
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { onAddIngredientsToShopping() }
                        ) {
                            Icon(
                                Icons.Filled.AddCircleOutline,
                                contentDescription = null,
                                tint = KosOrange,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Masuk Belanja",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = KosOrange
                            )
                        }
                    }

                    recipe.ingredients.forEachIndexed { idx, ingredient ->
                        Surface(
                            onClick = { checkedIngredients[idx] = !checkedIngredients[idx] },
                            color = KosCream.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Checkbox(
                                    checked = checkedIngredients[idx],
                                    onCheckedChange = { checkedIngredients[idx] = it },
                                    colors = CheckboxDefaults.colors(checkedColor = KosGreen)
                                )
                                Text(
                                    text = ingredient,
                                    fontSize = 13.sp,
                                    color = if (checkedIngredients[idx]) KosMuted else KosDark,
                                    textDecoration = if (checkedIngredients[idx]) TextDecoration.LineThrough else null
                                )
                            }
                        }
                    }
                }

                // Cooking Steps Section
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "2. Langkah Mudah Diikuti",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        color = KosDark
                    )

                    recipe.steps.forEachIndexed { idx, step ->
                        Surface(
                            onClick = { checkedSteps[idx] = !checkedSteps[idx] },
                            color = if (checkedSteps[idx]) KosGreenLight.copy(alpha = 0.5f) else Color.White,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, KosBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Checkbox(
                                    checked = checkedSteps[idx],
                                    onCheckedChange = { checkedSteps[idx] = it },
                                    colors = CheckboxDefaults.colors(checkedColor = KosOrange)
                                )
                                Column(modifier = Modifier.padding(top = 10.dp)) {
                                    Text(
                                        text = "Langkah ${idx + 1}",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 12.sp,
                                        color = KosOrange
                                    )
                                    Text(
                                        text = step,
                                        fontSize = 13.sp,
                                        color = KosDark,
                                        lineHeight = 19.sp
                                    )
                                }
                            }
                        }
                    }
                }

                // Tips Anak Kos
                Surface(
                    color = KosCream,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, KosBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text("💡", fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "TIPS ANAK KOS",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = KosDark
                            )
                            Text(
                                text = recipe.tips,
                                fontSize = 13.sp,
                                color = KosMuted,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatBox(label: String, value: String, valueColor: Color, modifier: Modifier = Modifier) {
    Surface(
        color = Color.White.copy(alpha = 0.9f),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp)
        ) {
            Text(label, fontSize = 10.sp, color = KosMuted)
            Text(
                text = value,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                color = valueColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
