package com.example.dapurkos.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dapurkos.model.ShoppingItem
import com.example.dapurkos.model.formatRupiah
import com.example.dapurkos.theme.*

@Composable
fun BelanjaHematScreen(
    shoppingList: List<ShoppingItem>,
    onAddItem: (String, Int) -> Unit,
    onToggleItem: (Long) -> Unit,
    onDeleteItem: (Long) -> Unit,
    onClearChecked: () -> Unit
) {
    var itemName by remember { mutableStateOf("") }
    var itemPrice by remember { mutableStateOf("") }

    val totalAmount = shoppingList.sumOf { it.price }
    val targetBudget = 15000
    val progress = (totalAmount.toFloat() / targetBudget.toFloat()).coerceIn(0f, 1f)
    val isSafe = totalAmount <= targetBudget

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        // Budget Tracker Card
        item {
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, KosBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Target Budget Kos", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Surface(color = KosGreenLight, shape = CircleShape) {
                            Text(
                                text = "Target < Rp 15.000",
                                color = KosGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text("Estimasi Total Belanja", fontSize = 12.sp, color = KosMuted)
                        Text(
                            text = formatRupiah(totalAmount),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = KosDark
                        )
                    }

                    LinearProgressIndicator(
                        progress = { progress },
                        color = if (isSafe) KosGreen else KosOrange,
                        trackColor = KosCream,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape)
                    )

                    Text(
                        text = if (isSafe) {
                            "Aman! Masih sisa ${formatRupiah(targetBudget - totalAmount)} dari target Rp 15.000."
                        } else {
                            "Melebihi target hemat sebesar ${formatRupiah(totalAmount - targetBudget)}."
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isSafe) KosGreen else KosOrange
                    )
                }
            }
        }

        // Notebook Shopping List Card
        item {
            Surface(
                color = Color(0xFFFFFDF9),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.5.dp, KosBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    // Notebook Header
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(KosGreen)
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Filled.EditNote,
                                contentDescription = null,
                                tint = Color(0xFFFDE68A)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Catatan Belanja Hemat",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                        Surface(
                            onClick = onClearChecked,
                            color = Color.White.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "Bersihkan Selesai",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }

                    // Form Input
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = itemName,
                            onValueChange = { itemName = it },
                            placeholder = { Text("Nama bahan (misal: Telur 2 butir)", fontSize = 13.sp) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = itemPrice,
                                onValueChange = { itemPrice = it.filter { ch -> ch.isDigit() } },
                                placeholder = { Text("Harga (Rp)", fontSize = 13.sp) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.weight(1f)
                            )
                            Button(
                                onClick = {
                                    if (itemName.isNotBlank()) {
                                        onAddItem(itemName.trim(), itemPrice.toIntOrNull() ?: 0)
                                        itemName = ""
                                        itemPrice = ""
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = KosOrange),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.height(56.dp)
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = null)
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Tambah", fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        if (shoppingList.isEmpty()) {
                            Text(
                                text = "Daftar belanja masih kosong. Tambahkan bahan di atas atau langsung dari halaman resep!",
                                fontSize = 13.sp,
                                color = KosMuted,
                                modifier = Modifier.padding(vertical = 16.dp)
                            )
                        } else {
                            shoppingList.forEach { item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onToggleItem(item.id) }
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Checkbox(
                                            checked = item.checked,
                                            onCheckedChange = { onToggleItem(item.id) },
                                            colors = CheckboxDefaults.colors(checkedColor = KosGreen)
                                        )
                                        Text(
                                            text = item.name,
                                            fontSize = 14.sp,
                                            color = if (item.checked) KosMuted else KosDark,
                                            textDecoration = if (item.checked) TextDecoration.LineThrough else null,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = if (item.price > 0) formatRupiah(item.price) else "-",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (item.checked) KosMuted else KosGreen
                                        )
                                        IconButton(onClick = { onDeleteItem(item.id) }) {
                                            Icon(
                                                Icons.Outlined.Delete,
                                                contentDescription = "Hapus",
                                                tint = KosMuted,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                                HorizontalDivider(color = KosBorder.copy(alpha = 0.5f))
                            }
                        }
                    }
                }
            }
        }
    }
}
