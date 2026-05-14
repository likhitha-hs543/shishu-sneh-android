package com.shishusneh.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.shishusneh.app.ui.components.GlassCard
import com.shishusneh.app.ui.theme.BlushWhite
import com.shishusneh.app.ui.theme.DeepPink
import com.shishusneh.app.ui.theme.Pink80
import com.shishusneh.app.ui.viewmodel.OnboardingViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(userId: String) {
    val vm: OnboardingViewModel = viewModel()
    val submitting by vm.submitting.collectAsState()

    var name by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf<Date?>(null) }
    var gender by remember { mutableStateOf("boy") }
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()
    val fmt = remember { SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()) }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        selectedDate = Date(it)
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(BlushWhite, Color(0xFFFFE4EC), BlushWhite)))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    Text("Welcome to\nShishu-Sneh", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = DeepPink, lineHeight = 34.sp)
                    Text("Let's set up your baby's profile", fontSize = 14.sp, color = Color(0xFF888888))

                    // Baby Name
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("BABY'S FIRST NAME", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFAAAAAA), letterSpacing = 1.sp)
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            placeholder = { Text("e.g. Aarav") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Pink80,
                                unfocusedBorderColor = Color(0xFFDDDDDD),
                                focusedContainerColor = Color(0x44FFFFFF),
                                unfocusedContainerColor = Color(0x44FFFFFF)
                            ),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                        )
                    }

                    // Date of Birth
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("DATE OF BIRTH", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFAAAAAA), letterSpacing = 1.sp)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .background(Color(0x44FFFFFF), RoundedCornerShape(16.dp))
                                .clickable { showDatePicker = true }
                                .padding(horizontal = 16.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Text(
                                text = selectedDate?.let { fmt.format(it) } ?: "Select date of birth",
                                color = if (selectedDate != null) Color(0xFF333333) else Color(0xFFAAAAAA),
                                fontSize = 16.sp
                            )
                        }
                    }

                    // Gender
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("GENDER", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFAAAAAA), letterSpacing = 1.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            listOf("boy", "girl", "other").forEach { g ->
                                val selected = gender == g
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp)
                                        .background(
                                            if (selected) Pink80 else Color(0x44FFFFFF),
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable { gender = g },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = g.replaceFirstChar { it.uppercase() },
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) Color.White else Color(0xFF888888)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(4.dp))

                    Button(
                        onClick = {
                            selectedDate?.let { vm.createProfile(userId, name, it, gender) }
                        },
                        enabled = !submitting && name.isNotBlank() && selectedDate != null,
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Pink80)
                    ) {
                        Text(
                            text = if (submitting) "Setting up…" else "Create Baby Profile",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}
