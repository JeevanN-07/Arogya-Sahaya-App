package com.example.arogya_sahaya_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.arogya_sahaya_app.ui.components.BottomNavBar
import com.example.arogya_sahaya_app.ui.navigation.Screen
import com.example.arogya_sahaya_app.ui.viewmodels.ProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = viewModel()
) {
    val userProfile by viewModel.userProfile.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF0FAF7))
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.navigateUp() }) {
                    Icon(Icons.Filled.ArrowBack, "Back", tint = MaterialTheme.colorScheme.onSurface)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "DIGITAL HEALTH PASS",
                    style = MaterialTheme.typography.titleMedium.copy(letterSpacing = 1.sp, fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { navController.navigate(Screen.ProfileSetup.route) }) {
                    Icon(Icons.Filled.Edit, "Edit Profile", tint = MaterialTheme.colorScheme.primary)
                }
            }
        },
        bottomBar = {
            BottomNavBar(navController, Screen.Profile.route)
        }
    ) { paddingValues ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            val profile = userProfile
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFF0FAF7),
                                Color(0xFFF8FCFB)
                            )
                        )
                    )
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp),
                contentPadding = PaddingValues(top = 16.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Main ID Card
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(16.dp, RoundedCornerShape(24.dp), spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
                            .background(Color.White, RoundedCornerShape(24.dp))
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        // Avatar & Name
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(96.dp)
                                    .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
                                    .border(4.dp, MaterialTheme.colorScheme.secondary, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.Person, "Avatar", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(profile?.name?.takeIf { it.isNotBlank() } ?: "Unknown User", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                                val ageText = profile?.age?.takeIf { it.isNotBlank() }?.let { "Age: $it" } ?: "Age: N/A"
                                val genderText = profile?.gender?.takeIf { it.isNotBlank() } ?: "Unspecified"
                                Text("$ageText • $genderText", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.outline)
                                Text(profile?.phone?.takeIf { it.isNotBlank() } ?: "No phone", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                            }
                        }

                        // Blood Group & Allergies
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Blood Group", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFFFFEBEE), RoundedCornerShape(8.dp))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(profile?.bloodGroup?.takeIf { it.isNotBlank() } ?: "N/A", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Color(0xFFC62828))
                                }
                            }
                            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Allergies", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    val allergiesList = profile?.allergies?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() } ?: emptyList()
                                    if (allergiesList.isEmpty()) {
                                        Text("None reported", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                                    } else {
                                        allergiesList.take(2).forEach { allergy ->
                                            Box(modifier = Modifier.background(Color(0xFFFFF3E0), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)) {
                                                Text(allergy, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color(0xFFEF6C00))
                                            }
                                        }
                                        if (allergiesList.size > 2) {
                                            Text("+${allergiesList.size - 2}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.outline)
                                        }
                                    }
                                }
                            }
                        }

                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))

                        // Barcode placeholder
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.height(48.dp)) {
                                // simple lines for barcode
                                listOf(4, 2, 6, 2, 2, 4, 8, 2, 4, 2, 6, 4).forEach { width ->
                                    Box(modifier = Modifier.width(width.dp).fillMaxHeight().background(MaterialTheme.colorScheme.onSurface))
                                }
                            }
                            Text("ID: ${profile?.uid?.take(8)?.uppercase() ?: "NX-0000"}", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp), color = MaterialTheme.colorScheme.outline)
                        }
                    }
                }

                // TRIGGER SOS
                item {
                    Button(
                        onClick = { navController.navigate(Screen.EmergencySos.route) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .shadow(12.dp, RoundedCornerShape(16.dp), spotColor = Color(0xFFC82323).copy(alpha = 0.3f)),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC82323))
                    ) {
                        Icon(Icons.Filled.Warning, "Warning", modifier = Modifier.padding(end = 12.dp))
                        Text("TRIGGER SOS", style = MaterialTheme.typography.titleMedium.copy(letterSpacing = 1.sp, fontWeight = FontWeight.ExtraBold))
                    }
                }

                // Expandable Sections
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        ProfileSection(
                            title = "Medications",
                            subtitle = "Active Prescriptions",
                            icon = Icons.Filled.Medication,
                            iconBg = MaterialTheme.colorScheme.secondaryContainer,
                            iconTint = MaterialTheme.colorScheme.onSecondaryContainer,
                            count = "View"
                        )
                        ProfileSection(
                            title = "Medical History",
                            subtitle = "Conditions, Surgeries",
                            icon = Icons.Filled.History,
                            iconBg = MaterialTheme.colorScheme.primaryContainer,
                            iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
                            count = "View"
                        )
                        ProfileSection(
                            title = "Emergency Contacts",
                            subtitle = "Family, Doctor",
                            icon = Icons.Filled.ContactPhone,
                            iconBg = Color(0xFFFFF3E0),
                            iconTint = Color(0xFFE65100),
                            count = "View"
                        )
                    }
                }

                // Bottom Actions
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f))
                                .background(Color.White, RoundedCornerShape(16.dp))
                                .clickable { /* TODO */ }
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.PictureAsPdf, "Export", tint = MaterialTheme.colorScheme.primary)
                            Text("Export PDF", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                        }
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f))
                                .background(Color.White, RoundedCornerShape(16.dp))
                                .clickable { /* TODO */ }
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.Share, "Share", tint = MaterialTheme.colorScheme.primary)
                            Text("Share Access", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { /*TODO*/ }) {
                            Text("Privacy", color = MaterialTheme.colorScheme.outline)
                        }
                        Text("•", color = MaterialTheme.colorScheme.outline)
                        TextButton(onClick = { /*TODO*/ }) {
                            Text("Settings", color = MaterialTheme.colorScheme.outline)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileSection(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBg: Color,
    iconTint: Color,
    count: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f))
            .background(Color.White, RoundedCornerShape(16.dp))
            .clickable { /* TODO */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(iconBg, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = title, tint = iconTint)
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(count, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(Icons.Filled.KeyboardArrowDown, "Expand", tint = MaterialTheme.colorScheme.outline)
    }
}
