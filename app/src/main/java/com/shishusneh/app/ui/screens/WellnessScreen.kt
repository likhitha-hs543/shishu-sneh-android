package com.shishusneh.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shishusneh.app.data.model.Milestone
import com.shishusneh.app.data.model.Vaccination
import com.shishusneh.app.ui.components.GlassCard
import com.shishusneh.app.ui.theme.BlushWhite
import com.shishusneh.app.ui.theme.DeepPink
import com.shishusneh.app.ui.theme.Pink80
import com.shishusneh.app.ui.viewmodel.WellnessViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun WellnessScreen(
    userId: String,
    vaccinations: List<Vaccination>,
    milestones: List<Milestone>
) {
    val vm: WellnessViewModel = viewModel()
    var filter by remember { mutableStateOf("vaccines") }
    val dateFmt = remember { SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BlushWhite, Color(0xFFFFF0F5), BlushWhite)))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Wellness Tracker", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = DeepPink)
        Text("Vaccinations and milestones", fontSize = 13.sp, color = Color(0xFF888888))
        Spacer(Modifier.height(16.dp))

        // Segmented control
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0x44FFFFFF))
                .padding(4.dp)
        ) {
            listOf("vaccines" to "Vaccines", "milestones" to "Milestones").forEach { (key, label) ->
                val selected = filter == key
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (selected) Pink80 else Color.Transparent)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { filter = key }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        label,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = if (selected) Color.White else Color(0xFF888888)
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        if (filter == "vaccines") {
            vaccinations.forEach { vac ->
                GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                vac.name, fontWeight = FontWeight.Bold, fontSize = 16.sp,
                                color = if (vac.completed) Color(0xFF888888) else Color(0xFF222222)
                            )
                            Text("Prevents: ${vac.disease}", fontSize = 12.sp, color = Pink80, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(6.dp))
                            Text("Due: ${dateFmt.format(vac.dueDate.toDate())}", fontSize = 12.sp, color = Color(0xFF888888))
                        }
                        IconButton(onClick = { vm.toggleVaccination(userId, vac.id, vac.completed) }) {
                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = "Toggle",
                                tint = if (vac.completed) Color(0xFF43A047) else Pink80,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
        } else {
            milestones.forEach { mil ->
                GlassCard(modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(Color(0x22FF80AB)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = Pink80, modifier = Modifier.size(24.dp))
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                mil.name, fontWeight = FontWeight.Bold, fontSize = 14.sp,
                                color = if (mil.completed) Color(0xFF888888) else Color(0xFF222222)
                            )
                            Text(mil.category, fontSize = 10.sp, color = Color(0xFFAAAAAA), fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
                        }
                        IconButton(onClick = { vm.toggleMilestone(userId, mil.id, mil.completed) }) {
                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = "Toggle",
                                tint = if (mil.completed) Color(0xFF43A047) else Color(0xFFCCCCCC),
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
            }
        }
        Spacer(Modifier.height(80.dp))
    }
}
