package com.shishusneh.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shishusneh.app.data.model.WeightEntry
import com.shishusneh.app.ui.components.GlassCard
import com.shishusneh.app.ui.theme.BlushWhite
import com.shishusneh.app.ui.theme.DeepPink
import com.shishusneh.app.ui.theme.Pink80
import com.shishusneh.app.ui.theme.PurpleHeader
import com.shishusneh.app.ui.viewmodel.GrowthViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun GrowthScreen(userId: String, growthData: List<WeightEntry>) {
    val vm: GrowthViewModel = viewModel()
    val submitting by vm.submitting.collectAsState()
    val success by vm.success.collectAsState()

    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    val dateFmt = remember { SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()) }

    LaunchedEffect(success) {
        if (success) {
            weight = ""
            height = ""
            vm.resetSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BlushWhite, Color(0xFFFFF0F5), BlushWhite)))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Growth Tracker", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DeepPink)
        Text("Track weight & height over time", fontSize = 13.sp, color = Color(0xFF888888))
        Spacer(Modifier.height(20.dp))

        // Add Entry Card
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Add New Reading", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PurpleHeader)

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("WEIGHT (kg)", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFAAAAAA), letterSpacing = 1.sp)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(
                            value = weight,
                            onValueChange = { weight = it },
                            placeholder = { Text("e.g. 5.4") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Pink80, unfocusedBorderColor = Color(0xFFDDDDDD),
                                focusedContainerColor = Color(0x44FFFFFF), unfocusedContainerColor = Color(0x44FFFFFF)
                            )
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text("HEIGHT (cm)", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFAAAAAA), letterSpacing = 1.sp)
                        Spacer(Modifier.height(4.dp))
                        OutlinedTextField(
                            value = height,
                            onValueChange = { height = it },
                            placeholder = { Text("e.g. 62") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Pink80, unfocusedBorderColor = Color(0xFFDDDDDD),
                                focusedContainerColor = Color(0x44FFFFFF), unfocusedContainerColor = Color(0x44FFFFFF)
                            )
                        )
                    }
                }

                Button(
                    onClick = {
                        val w = weight.toDoubleOrNull() ?: return@Button
                        val h = height.toDoubleOrNull()
                        vm.addEntry(userId, w, h)
                    },
                    enabled = !submitting && weight.toDoubleOrNull() != null,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Pink80)
                ) {
                    Text(if (submitting) "Saving…" else "Save Record", fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        // Recent Records
        Text("Recent Records", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PurpleHeader)
        Spacer(Modifier.height(10.dp))

        if (growthData.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
                Text("No weight records found.", color = Color(0xFFAAAAAA), fontSize = 14.sp)
            }
        } else {
            growthData.reversed().take(10).forEach { entry ->
                GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(Color(0x22FF80AB)),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Default.AccessTime, contentDescription = null, tint = Pink80, modifier = Modifier.size(20.dp)) }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(dateFmt.format(entry.date.toDate()), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Text(
                                entry.height?.let { "${it} cm" } ?: "Height not recorded",
                                fontSize = 11.sp, color = Color(0xFF888888)
                            )
                        }
                        Text("${entry.weight} kg", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DeepPink)
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
        }

        Spacer(Modifier.height(80.dp))
    }
}
