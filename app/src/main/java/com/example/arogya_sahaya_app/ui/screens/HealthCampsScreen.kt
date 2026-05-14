package com.example.arogya_sahaya_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.arogya_sahaya_app.ui.components.BottomNavBar
import com.example.arogya_sahaya_app.ui.navigation.Screen
import com.example.arogya_sahaya_app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthCampsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Camps", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        bottomBar = {
            BottomNavBar(navController, Screen.HealthCamps.route)
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /*TODO*/ },
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary,
                icon = { Icon(Icons.Filled.Call, "Call") },
                text = { Text("Call ASHA Worker", style = MaterialTheme.typography.labelLarge) },
                shape = RoundedCornerShape(28.dp),
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .shadow(32.dp, RoundedCornerShape(28.dp), spotColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            contentPadding = PaddingValues(top = 24.dp, bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Calendar Section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SurfaceContainerLow, RoundedCornerShape(12.dp))
                        .border(1.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("October 2024", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Icon(Icons.Filled.ChevronLeft, "Previous", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.clickable { })
                            Icon(Icons.Filled.ChevronRight, "Next", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.clickable { })
                        }
                    }

                    // Calendar Grid
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                            listOf("Su", "Mo", "Tu", "We", "Th", "Fr", "Sa").forEach { day ->
                                Text(
                                    text = day,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.outline,
                                    modifier = Modifier.weight(1f).padding(vertical = 8.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        val days = listOf(
                            29, 30, 1, 2, 3, 4, 5,
                            6, 7, 8, 9, 10, 11, 12,
                            13, 14, 15, 16, 17, 18, 19
                        )

                        for (i in days.indices step 7) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                for (j in 0 until 7) {
                                    if (i + j < days.size) {
                                        val day = days[i + j]
                                        val isPrevMonth = i == 0 && j < 2
                                        val isHighlighted = day == 7 || day == 18

                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(56.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (isHighlighted && !isPrevMonth) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(48.dp)
                                                        .background(MaterialTheme.colorScheme.secondaryContainer, CircleShape)
                                                        .border(2.dp, MaterialTheme.colorScheme.secondary, CircleShape),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(day.toString(), style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                                                }
                                            } else {
                                                Text(
                                                    text = day.toString(),
                                                    style = MaterialTheme.typography.bodyLarge,
                                                    color = if (isPrevMonth) MaterialTheme.colorScheme.outlineVariant else MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    } else {
                                        Box(modifier = Modifier.weight(1f).height(56.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Upcoming Camps Header
            item {
                Text("Upcoming Camps", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 16.dp))
            }

            // Camp List
            item {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    CampCard(
                        day = "07",
                        month = "OCT",
                        title = "Diabetes Checkup",
                        location = "Panchayat Bhavan",
                        time = "09:00 AM - 02:00 PM",
                        dateBg = MaterialTheme.colorScheme.secondaryContainer,
                        dateTint = MaterialTheme.colorScheme.onSecondaryContainer,
                        titleColor = MaterialTheme.colorScheme.secondary
                    )
                    CampCard(
                        day = "18",
                        month = "OCT",
                        title = "Eye Vaccination",
                        location = "Village Primary School",
                        time = "10:00 AM - 04:00 PM",
                        dateBg = PrimaryFixed,
                        dateTint = MaterialTheme.colorScheme.primary,
                        titleColor = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@Composable
fun CampCard(
    day: String,
    month: String,
    title: String,
    location: String,
    time: String,
    dateBg: Color,
    dateTint: Color,
    titleColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(24.dp, RoundedCornerShape(12.dp), spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp))
            .border(2.dp, SurfaceContainerHighest, RoundedCornerShape(12.dp))
            .padding(24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier
                .size(64.dp)
                .background(dateBg, RoundedCornerShape(12.dp)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(month, style = MaterialTheme.typography.labelLarge, color = dateTint)
            Text(day, style = MaterialTheme.typography.headlineMedium, color = dateTint)
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = titleColor)
            Text(location, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 4.dp)) {
                Icon(Icons.Filled.Schedule, contentDescription = "Time", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
                Text(time, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

