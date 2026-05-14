package com.shishusneh.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shishusneh.app.data.constants.MILESTONES_LIST
import com.shishusneh.app.data.model.BabyProfile
import com.shishusneh.app.data.model.Milestone
import com.shishusneh.app.data.model.Vaccination
import com.shishusneh.app.data.model.WeightEntry
import com.shishusneh.app.ui.components.ChartPoint
import com.shishusneh.app.ui.components.GlassCard
import com.shishusneh.app.ui.components.GrowthChart
import com.shishusneh.app.ui.theme.BlushWhite
import com.shishusneh.app.ui.theme.DeepPink
import com.shishusneh.app.ui.theme.OrangeAccent
import com.shishusneh.app.ui.theme.OrangeLight
import com.shishusneh.app.ui.theme.Pink80
import com.shishusneh.app.ui.theme.PurpleHeader
import com.shishusneh.app.ui.theme.TealAccent
import com.shishusneh.app.ui.theme.TealLight
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

@Composable
fun DashboardScreen(
    profile: BabyProfile,
    growthData: List<WeightEntry>,
    vaccinations: List<Vaccination>,
    milestones: List<Milestone>,
    babyAgeWeeks: Int
) {
    val dateFmt = remember { SimpleDateFormat("MMM d", Locale.getDefault()) }
    val dueDateFmt = remember { SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()) }

    val chartData = remember(growthData) {
        growthData.map { ChartPoint(dateFmt.format(it.date.toDate()), it.weight) }
    }

    val nextVaccination = vaccinations.firstOrNull { !it.completed }
    val recentMilestone = MILESTONES_LIST.firstOrNull { def ->
        def.weeks <= babyAgeWeeks && milestones.none { it.name == def.name && it.completed }
    }
    val completedMilestones = milestones.filter { it.completed }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BlushWhite, Color(0xFFFFF0F5), BlushWhite)))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Growth Chart Card
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Growth Tracker", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = PurpleHeader)
                        Text("Weight (kg) progress", fontSize = 12.sp, color = Color(0xFF888888))
                    }
                    if (chartData.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color(0x66FFFFFF))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                "Current: ${chartData.last().value} kg",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = DeepPink
                            )
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                if (chartData.size >= 2) {
                    GrowthChart(data = chartData, modifier = Modifier.fillMaxWidth().height(200.dp))
                } else {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(180.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.ChildCare, contentDescription = null, tint = Color(0x44FF80AB), modifier = Modifier.size(48.dp))
                            Spacer(Modifier.height(8.dp))
                            Text("No growth data yet. Add a reading!", color = Color(0xFFAAAAAA), fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Immunization + Feeding row
        Row(modifier = Modifier.fillMaxWidth()) {
            // Immunization Card
            GlassCard(modifier = Modifier.weight(1f).background(OrangeLight.copy(alpha = 0.5f))) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(36.dp).clip(RoundedCornerShape(10.dp)).background(OrangeAccent),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Default.Shield, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp)) }
                        Spacer(Modifier.width(8.dp))
                        Text("Immunization", fontWeight = FontWeight.Bold, color = Color(0xFF7B3800), fontSize = 13.sp)
                    }
                    Spacer(Modifier.height(10.dp))
                    if (nextVaccination != null) {
                        Box(
                            modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(Color(0x66FFFFFF)).padding(10.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(nextVaccination.name, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                                    Spacer(Modifier.width(4.dp))
                                    Box(
                                        modifier = Modifier.clip(CircleShape).background(Color(0xFFEF5350)).padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) { Text("UPCOMING", fontSize = 8.sp, color = Color.White, fontWeight = FontWeight.Bold) }
                                }
                                Text(dueDateFmt.format(nextVaccination.dueDate.toDate()), fontSize = 10.sp, color = Color(0xFF888888))
                            }
                        }
                    } else {
                        Text("All set for now!", fontSize = 12.sp, color = Color(0xFF7B3800))
                    }
                }
            }

            Spacer(Modifier.width(12.dp))

            // Feeding Tip Card
            GlassCard(modifier = Modifier.weight(1f).background(TealLight.copy(alpha = 0.5f))) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(36.dp).clip(RoundedCornerShape(10.dp)).background(TealAccent),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Default.Restaurant, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp)) }
                        Spacer(Modifier.width(8.dp))
                        Text("Feeding Tip", fontWeight = FontWeight.Bold, color = Color(0xFF004D40), fontSize = 13.sp)
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = if (babyAgeWeeks < 24)
                            "Breast milk is enough for hydration even in summer. No water before 6 months."
                        else
                            "Start with simple fruit purees and mashed vegetables once a day alongside breast milk.",
                        fontSize = 11.sp,
                        color = Color(0xFF00695C),
                        lineHeight = 16.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Milestones Card
        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                Text("Milestones", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = PurpleHeader)
                Spacer(Modifier.height(12.dp))
                completedMilestones.take(2).forEach { m ->
                    Row(modifier = Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Pink80, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(m.name, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Text(m.category, fontSize = 11.sp, color = Color(0xFF888888))
                        }
                    }
                }
                if (recentMilestone != null) {
                    Row(modifier = Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(20.dp).clip(CircleShape).background(Color(0xFFDDDDDD)))
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(recentMilestone.name, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Text("Suggested for Week ${recentMilestone.weeks}", fontSize = 10.sp, color = Pink80, fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
                        }
                    }
                }
                if (completedMilestones.isEmpty() && recentMilestone == null) {
                    Text("Record milestones as baby grows!", fontSize = 13.sp, color = Color(0xFFAAAAAA), modifier = Modifier.padding(vertical = 12.dp))
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Weekly Guide Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(DeepPink)
                .padding(20.dp)
        ) {
            Column {
                Text("WEEKLY GUIDE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White.copy(alpha = 0.7f), letterSpacing = 1.sp)
                Spacer(Modifier.height(4.dp))
                Text("Week $babyAgeWeeks: Developmental Peek", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Your baby is ${babyAgeWeeks / 4} months old! At this stage, they start to recognize familiar faces and respond to sounds. Try showing them bright colourful books!",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(Modifier.height(80.dp)) // bottom nav padding
    }
}
