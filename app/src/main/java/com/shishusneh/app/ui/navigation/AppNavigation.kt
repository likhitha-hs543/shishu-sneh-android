package com.shishusneh.app.ui.navigation

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shishusneh.app.ui.screens.MainScreen
import com.shishusneh.app.ui.screens.OnboardingScreen
import com.shishusneh.app.ui.theme.BlushWhite
import com.shishusneh.app.ui.theme.DeepPink
import com.shishusneh.app.ui.theme.Pink80
import com.shishusneh.app.ui.viewmodel.AuthState
import com.shishusneh.app.ui.viewmodel.MainViewModel
import java.util.concurrent.TimeUnit

@Composable
fun AppNavigation() {
    val vm: MainViewModel = viewModel()
    val authState by vm.authState.collectAsState()
    val profileLoading by vm.profileLoading.collectAsState()
    val profile by vm.profile.collectAsState()
    val growthData by vm.growthData.collectAsState()
    val vaccinations by vm.vaccinations.collectAsState()
    val milestones by vm.milestones.collectAsState()

    val babyAgeWeeks by remember {
        derivedStateOf {
            val p = profile ?: return@derivedStateOf 0
            val diffMs = System.currentTimeMillis() - p.birthDate.toDate().time
            TimeUnit.MILLISECONDS.toDays(diffMs).toInt() / 7
        }
    }

    when (val state = authState) {
        is AuthState.Loading -> LoadingScreen("Starting up…")
        is AuthState.Error   -> ErrorScreen()
        is AuthState.Ready   -> {
            val userId = state.userId
            when {
                profileLoading && profile == null -> LoadingScreen("Loading your data…")
                profile == null -> OnboardingScreen(userId = userId)
                else -> MainScreen(
                    userId = userId,
                    profile = profile!!,
                    growthData = growthData,
                    vaccinations = vaccinations,
                    milestones = milestones,
                    babyAgeWeeks = babyAgeWeeks
                )
            }
        }
    }
}

@Composable
private fun LoadingScreen(message: String = "Loading…") {
    val infiniteTransition = rememberInfiniteTransition(label = "loading")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f, targetValue = 1.2f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "scale"
    )
    Box(
        modifier = Modifier.fillMaxSize().background(BlushWhite),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(Pink80)
            )
            Spacer(Modifier.height(20.dp))
            Text(message, color = Color(0xFFAAAAAA), fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun ErrorScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(BlushWhite),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("⚠️", fontSize = 48.sp)
            Spacer(Modifier.height(12.dp))
            Text("Could not connect to server", color = DeepPink, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(Modifier.height(6.dp))
            Text("Please check your internet connection\nand restart the app.", color = Color(0xFF888888), fontSize = 13.sp)
        }
    }
}
