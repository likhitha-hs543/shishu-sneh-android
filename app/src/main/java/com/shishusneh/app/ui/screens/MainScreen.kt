package com.shishusneh.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shishusneh.app.data.model.BabyProfile
import com.shishusneh.app.data.model.Milestone
import com.shishusneh.app.data.model.Vaccination
import com.shishusneh.app.data.model.WeightEntry
import com.shishusneh.app.ui.theme.DeepPink
import com.shishusneh.app.ui.theme.Pink80

@Composable
fun MainScreen(
    userId: String,
    profile: BabyProfile,
    growthData: List<WeightEntry>,
    vaccinations: List<Vaccination>,
    milestones: List<Milestone>,
    babyAgeWeeks: Int
) {
    var activeTab by remember { mutableStateOf("dashboard") }

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(4.dp)
                    .background(Color(0xCCFFFFFF))
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Logo icon
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Pink80),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.ChildCare,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Shishu-Sneh",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = DeepPink
                        )
                        Text(
                            "Digital Elder",
                            fontSize = 10.sp,
                            color = Pink80,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                    // Baby info on the right
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            "Baby ${profile.name}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF333333)
                        )
                        Text(
                            "$babyAgeWeeks wks · ${babyAgeWeeks / 4} months",
                            fontSize = 11.sp,
                            color = Color(0xFF888888)
                        )
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xCCFFFFFF),
                tonalElevation = 0.dp
            ) {
                listOf(
                    Triple("dashboard", Icons.Default.FitnessCenter, "Dashboard"),
                    Triple("growth", Icons.Default.MonitorWeight, "Growth"),
                    Triple("wellness", Icons.Default.EmojiEvents, "Wellness")
                ).forEach { (tab, icon, label) ->
                    NavigationBarItem(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        icon = { Icon(icon, contentDescription = label) },
                        label = {
                            Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = DeepPink,
                            selectedTextColor = DeepPink,
                            indicatorColor = Color(0x33FF80AB),
                            unselectedIconColor = Color(0xFFAAAAAA),
                            unselectedTextColor = Color(0xFFAAAAAA)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            when (activeTab) {
                "dashboard" -> DashboardScreen(
                    profile, growthData, vaccinations, milestones, babyAgeWeeks
                )
                "growth"    -> GrowthScreen(userId, growthData)
                "wellness"  -> WellnessScreen(userId, vaccinations, milestones)
            }
        }
    }
}
