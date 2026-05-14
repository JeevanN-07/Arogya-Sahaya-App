package com.example.arogya_sahaya_app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencySosScreen(navController: NavController) {
    // Pulse animation
    val infiniteTransition = rememberInfiniteTransition()
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Emergency Help", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, "Back", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Status Header
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Emergency Active", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.error)
                Text("Help is being contacted", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            // Central SOS Action
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                // Pulsing Ring
                Box(
                    modifier = Modifier
                        .size(300.dp)
                        .drawBehind {
                            drawCircle(
                                color = Color(0xFFBA1A1A).copy(alpha = pulseAlpha),
                                radius = size.minDimension / 2 * pulseScale
                            )
                        }
                )

                // Main Button
                Box(
                    modifier = Modifier
                        .size(256.dp)
                        .shadow(32.dp, CircleShape, spotColor = MaterialTheme.colorScheme.error.copy(alpha = 0.3f))
                        .background(MaterialTheme.colorScheme.error, CircleShape)
                        .border(8.dp, MaterialTheme.colorScheme.errorContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("SOS", style = MaterialTheme.typography.headlineLarge.copy(fontSize = 64.sp), color = MaterialTheme.colorScheme.onError)
                        Text("00:08", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onError.copy(alpha = 0.9f))
                    }
                }

                // Decorative Progress Ring (Simulation)
                CircularProgressIndicator(
                    progress = 0.3f,
                    modifier = Modifier.size(320.dp),
                    color = MaterialTheme.colorScheme.error,
                    strokeWidth = 2.dp,
                    trackColor = Color.Transparent
                )
            }

            // Secondary Actions Grid
            Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(24.dp)) {
                // Outgoing Call Simulation Card
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(16.dp, RoundedCornerShape(12.dp))
                        .background(com.example.arogya_sahaya_app.ui.theme.SurfaceContainer, RoundedCornerShape(12.dp))
                        .border(2.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
                        .padding(24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            AsyncImage(
                                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBAxdbgo1DsCCtQzaKu68VOCt97Q6WwuplzGxu8qspYh_CUlVcyo_qoSwzlCN7Ao94BjG8RNcIftA7G5hCBW6C29NSjYNkIkakgUiB0i99XvTp_KFjGTZYSOUM6R8wvZpLk4mgUPddYyYDz_0egK9u62qtBSDGuFrcMAj4RcWhAKPP0FeWY7XhR7HMZh1U9-y9bneJ6jEOQZDziaQLCVIAoPFo1WuTuIrZPUz29M3P72_R0ZfeQXvCuqY1l1XJ4If_AujbXQOVTNXOK",
                                contentDescription = "Doctor Profile",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        Column {
                            Text("Dr. Sharma", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            Text("Calling primary clinic...", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(MaterialTheme.colorScheme.error, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.CallEnd, contentDescription = "End Call", tint = MaterialTheme.colorScheme.onError)
                    }
                }

                // Direct Quick Buttons
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = { /*TODO*/ },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .shadow(16.dp, RoundedCornerShape(12.dp), spotColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                    ) {
                        Icon(Icons.Filled.Call, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
                        Text("Call Family", style = MaterialTheme.typography.labelLarge)
                    }
                    Button(
                        onClick = { /*TODO*/ },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .shadow(16.dp, RoundedCornerShape(12.dp), spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Filled.LocalHospital, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
                        Text("Hospital", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            // Vital Stats Snippet
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.onBackground, RoundedCornerShape(12.dp))
                    .padding(24.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("BLOOD TYPE", style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp), color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f))
                    Text("O Positive", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimary)
                }
                Box(modifier = Modifier.width(1.dp).height(32.dp).background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("ALLERGIES", style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp), color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f))
                    Text("Penicillin", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimary)
                }
            }

            // Cancel Intent
            Text(
                text = "Cancel and Disarm Alert",
                style = MaterialTheme.typography.labelLarge.copy(textDecoration = TextDecoration.Underline),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.clickable { navController.popBackStack() }.padding(vertical = 16.dp)
            )

            // Map Context Footer
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            ) {
                AsyncImage(
                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXuDZLIW3PoX5P2IK6cHCcEkeEpgSuXNvCze4M7SUHMe2CPvs-mmYaXZ4LYkIcbPD1yy6FhyVicpFlOb8e_JJKKXzkKfoNh-ehY95zvwUuCLtK_VSfE06EEPiTCfCGoCOQPud8CYvx1gQI6VFIhUTEWpDECLVUwwbai4jsG8xy96_9DSbOYCNlG7UKfH8arpYtzTDXs9g27y1_FCeoehBDzqjrF5H5bDUzEwOIi7PegFQwxOfZ_5RUY3m1flH5zFBzDcWLBKT6KBOB_Pi",
                    contentDescription = "Map Location",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    alpha = 0.6f
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, com.example.arogya_sahaya_app.ui.theme.SurfaceContainerHigh)
                            )
                        )
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Text("GPS Location Sent: Sector 14, Mumbai", style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp), color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}

