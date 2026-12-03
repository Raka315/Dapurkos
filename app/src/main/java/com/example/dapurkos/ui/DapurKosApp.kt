package com.example.dapurkos.ui

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dapurkos.model.Recipe
import com.example.dapurkos.model.ShoppingItem
import com.example.dapurkos.theme.*
import com.example.dapurkos.ui.component.FilterBottomSheet
import com.example.dapurkos.ui.component.RecipeDetailBottomSheet
import com.example.dapurkos.ui.screen.BelanjaHematScreen
import com.example.dapurkos.ui.screen.BerandaScreen
import com.example.dapurkos.ui.screen.CariBahanScreen
import com.example.dapurkos.ui.screen.FavoritScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DapurKosApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("dapurkos_prefs", Context.MODE_PRIVATE) }

    // Navigation & Filter States
    var activeTab by remember { mutableIntStateOf(0) } // 0: Beranda, 1: Cari Bahan, 2: Favorit, 3: Belanja
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Semua") }
    var maxBudget by remember { mutableIntStateOf(25000) }
    var selectedTool by remember { mutableStateOf("Semua") }

    // Modals State
    var showFilterSheet by remember { mutableStateOf(false) }
    var selectedRecipeForDetail by remember { mutableStateOf<Recipe?>(null) }

    // Pantry State
    val selectedIngredients = remember { mutableStateListOf<String>() }

    // Favorites State (Persisted in SharedPreferences)
    val favoriteIds = remember {
        mutableStateListOf<String>().apply {
            val saved = prefs.getStringSet("favorites", emptySet()) ?: emptySet()
            addAll(saved)
        }
    }

    fun toggleFavorite(recipeId: String) {
        if (favoriteIds.contains(recipeId)) {
            favoriteIds.remove(recipeId)
            Toast.makeText(context, "Dihapus dari Favorit", Toast.LENGTH_SHORT).show()
        } else {
            favoriteIds.add(recipeId)
            Toast.makeText(context, "Disimpan ke Resep Favorit!", Toast.LENGTH_SHORT).show()
        }
        prefs.edit().putStringSet("favorites", favoriteIds.toSet()).apply()
    }

    // Shopping List State
    val shoppingList = remember {
        mutableStateListOf(
            ShoppingItem(1, "Telur (2 butir)", 4500, false),
            ShoppingItem(2, "Mie Instan", 3500, false),
            ShoppingItem(3, "Sayur Kangkung 1 ikat", 3000, false),
            ShoppingItem(4, "Bumbu dasar (bawang & cabai)", 3000, true)
        )
    }

    val hasActiveFilter = maxBudget < 25000 || selectedTool != "Semua"

    Scaffold(
        containerColor = KosCream,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KosCream.copy(alpha = 0.95f)
                ),
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { activeTab = 0 }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(KosGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Restaurant,
                                contentDescription = "Logo DapurKos",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Row {
                                Text(
                                    text = "Dapur",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 18.sp,
                                    color = KosDark
                                )
                                Text(
                                    text = "Kos",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 18.sp,
                                    color = KosOrange
                                )
                            }
                            Text(
                                text = "Enak. Murah. Cepat.",
                                fontSize = 11.sp,
                                color = KosMuted,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                },
                actions = {
                    Box(modifier = Modifier.padding(end = 12.dp)) {
                        OutlinedButton(
                            onClick = { showFilterSheet = true },
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, if (hasActiveFilter) KosOrange else KosBorder),
                            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                contentDescription = "Filter",
                                tint = KosOrange,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Filter",
                                color = KosDark,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp
                            )
                        }
                        if (hasActiveFilter) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(KosOrange)
                                    .align(Alignment.TopEnd)
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                val navItems = listOf(
                    Triple("Beranda", Icons.Filled.Home, Icons.Outlined.Home),
                    Triple("Cari Bahan", Icons.Filled.Kitchen, Icons.Outlined.Kitchen),
                    Triple("Favorit", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder),
                    Triple("Belanja", Icons.Filled.EditNote, Icons.Outlined.EditNote)
                )

                navItems.forEachIndexed { index, (label, filledIcon, outlinedIcon) ->
                    val selected = activeTab == index
                    NavigationBarItem(
                        selected = selected,
                        onClick = { activeTab = index },
                        icon = {
                            if (index == 2 && favoriteIds.isNotEmpty()) {
                                BadgedBox(
                                    badge = {
                                        Badge(containerColor = KosOrange, contentColor = Color.White) {
                                            Text(favoriteIds.size.toString(), fontSize = 10.sp)
                                        }
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (selected) filledIcon else outlinedIcon,
                                        contentDescription = label
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = if (selected) filledIcon else outlinedIcon,
                                    contentDescription = label
                                )
                            }
                        },
                        label = {
                            Text(
                                text = label,
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = KosGreen,
                            selectedTextColor = KosGreen,
                            indicatorColor = KosGreenLight,
                            unselectedIconColor = KosMuted,
                            unselectedTextColor = KosMuted
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (activeTab) {
                0 -> BerandaScreen(
                    searchQuery = searchQuery,
                    onSearchChange = { searchQuery = it },
                    selectedCategory = selectedCategory,
                    onCategorySelect = { selectedCategory = it },
                    maxBudget = maxBudget,
                    selectedTool = selectedTool,
                    favoriteIds = favoriteIds,
                    onToggleFavorite = ::toggleFavorite,
                    onOpenRecipe = { selectedRecipeForDetail = it },
                    onNavigateToPantry = { activeTab = 1 },
                    onResetFilters = {
                        searchQuery = ""
                        selectedCategory = "Semua"
                        maxBudget = 25000
                        selectedTool = "Semua"
                        Toast.makeText(context, "Semua filter direset", Toast.LENGTH_SHORT).show()
                    }
                )

                1 -> CariBahanScreen(
                    selectedIngredients = selectedIngredients,
                    onToggleIngredient = { item ->
                        if (selectedIngredients.contains(item)) selectedIngredients.remove(item)
                        else selectedIngredients.add(item)
                    },
                    onClearIngredients = { selectedIngredients.clear() },
                    favoriteIds = favoriteIds,
                    onToggleFavorite = ::toggleFavorite,
                    onOpenRecipe = { selectedRecipeForDetail = it }
                )

                2 -> FavoritScreen(
                    favoriteIds = favoriteIds,
                    onToggleFavorite = ::toggleFavorite,
                    onOpenRecipe = { selectedRecipeForDetail = it },
                    onExploreClick = { activeTab = 0 }
                )

                3 -> BelanjaHematScreen(
                    shoppingList = shoppingList,
                    onAddItem = { name, price ->
                        shoppingList.add(0, ShoppingItem(System.currentTimeMillis(), name, price, false))
                        Toast.makeText(context, "Bahan ditambahkan ke Belanja Hemat", Toast.LENGTH_SHORT).show()
                    },
                    onToggleItem = { id ->
                        val idx = shoppingList.indexOfFirst { it.id == id }
                        if (idx != -1) {
                            shoppingList[idx] = shoppingList[idx].copy(checked = !shoppingList[idx].checked)
                        }
                    },
                    onDeleteItem = { id ->
                        shoppingList.removeAll { it.id == id }
                    },
                    onClearChecked = {
                        val before = shoppingList.size
                        shoppingList.removeAll { it.checked }
                        if (shoppingList.size < before) {
                            Toast.makeText(context, "Item selesai dibersihkan", Toast.LENGTH_SHORT).show()
                        }
                    }
                )
            }
        }

        // ==========================================
        // BOTTOM SHEET: FILTER BIAYA & ALAT MASAK
        // ==========================================
        if (showFilterSheet) {
            FilterBottomSheet(
                currentMaxBudget = maxBudget,
                currentTool = selectedTool,
                onDismiss = { showFilterSheet = false },
                onApply = { newBudget, newTool ->
                    maxBudget = newBudget
                    selectedTool = newTool
                    showFilterSheet = false
                    activeTab = 0
                    Toast.makeText(context, "Filter berhasil diterapkan", Toast.LENGTH_SHORT).show()
                }
            )
        }

        // ==========================================
        // BOTTOM SHEET: DETAIL RESEP INTERAKTIF
        // ==========================================
        selectedRecipeForDetail?.let { recipe ->
            RecipeDetailBottomSheet(
                recipe = recipe,
                isFavorite = favoriteIds.contains(recipe.id),
                onToggleFavorite = { toggleFavorite(recipe.id) },
                onAddIngredientsToShopping = {
                    val approxPrice = ((recipe.price / recipe.ingredients.size) / 500) * 500
                    val shortTitle = recipe.title.split(" ").firstOrNull() ?: ""
                    recipe.ingredients.forEachIndexed { idx, ing ->
                        shoppingList.add(
                            0,
                            ShoppingItem(
                                id = System.currentTimeMillis() + idx,
                                name = "$ing ($shortTitle)",
                                price = approxPrice,
                                checked = false
                            )
                        )
                    }
                    Toast.makeText(
                        context,
                        "${recipe.ingredients.size} bahan masuk ke Belanja Hemat!",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                onDismiss = { selectedRecipeForDetail = null }
            )
        }
    }
}
