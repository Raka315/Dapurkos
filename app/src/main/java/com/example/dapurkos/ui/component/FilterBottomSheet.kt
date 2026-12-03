package com.example.dapurkos.ui.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dapurkos.data.TOOLS_DATA
import com.example.dapurkos.model.formatRupiah
import com.example.dapurkos.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterBottomSheet(
    currentMaxBudget: Int,
    currentTool: String,
    onDismiss: () -> Unit,
    onApply: (Int, String) -> Unit
) {
    var tempBudget by remember { mutableFloatStateOf(currentMaxBudget.toFloat()) }
    var tempTool by remember { mutableStateOf(currentTool) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Filter Sesuai Kebutuhan",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                color = KosDark
            )

            // Budget Slider
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Maksimal Budget", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(
                        text = if (tempBudget >= 25000f) "Semua Budget" else "≤ ${formatRupiah(tempBudget.toInt())}",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 14.sp,
                        color = KosOrange
                    )
                }
                Slider(
                    value = tempBudget,
                    onValueChange = { tempBudget = it },
                    valueRange = 5000f..25000f,
                    steps = 7,
                    colors = SliderDefaults.colors(
                        thumbColor = KosOrange,
                        activeTrackColor = KosOrange
                    )
                )
            }

            // Tool Selection
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Alat Masak yang Kamu Punya", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TOOLS_DATA.forEach { tool ->
                        val selected = tempTool == tool
                        Surface(
                            onClick = { tempTool = tool },
                            shape = RoundedCornerShape(14.dp),
                            color = if (selected) KosGreenLight else Color.White,
                            border = BorderStroke(1.dp, if (selected) KosGreen else KosBorder)
                        ) {
                            Text(
                                text = tool,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (selected) KosGreen else KosDark,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }

            // Action Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        tempBudget = 25000f
                        tempTool = "Semua"
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Reset", fontWeight = FontWeight.Bold, color = KosDark)
                }
                Button(
                    onClick = { onApply(tempBudget.toInt(), tempTool) },
                    colors = ButtonDefaults.buttonColors(containerColor = KosGreen),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text("Terapkan Filter", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
