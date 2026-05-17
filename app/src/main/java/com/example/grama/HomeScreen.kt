package com.example.grama

import android.content.Intent
import android.provider.AlarmClock
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {

    val context = LocalContext.current

    var currentPage by remember {
        mutableStateOf("dashboard")
    }

    when (currentPage) {

        "booking" -> {
            HallBookingScreen(
                onBack = {
                    currentPage = "dashboard"
                }
            )
        }

        "events" -> {
            EventBoardScreen(
                onBack = {
                    currentPage = "dashboard"
                }
            )
        }

        "maintenance" -> {
            MaintenanceScreen(
                onBack = {
                    currentPage = "dashboard"
                }
            )
        }

        "admin" -> {
            AdminScreen(
                onBack = {
                    currentPage = "dashboard"
                }
            )
        }

        "complaint" -> {
            ComplaintScreen(
                onBack = {
                    currentPage = "dashboard"
                }
            )
        }

        else -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF0F2027),
                                Color(0xFF203A43),
                                Color(0xFF2C5364)
                            )
                        )
                    )
                    .padding(20.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(40.dp))

                Text(
                    text = "Grama",
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Community Hall Management",
                    fontSize = 18.sp,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Serving Our Village Community",
                    fontSize = 15.sp,
                    color = Color.LightGray
                )

                Spacer(modifier = Modifier.height(40.dp))

                DashboardCard(
                    title = "🏛 Book Hall",
                    onClick = {
                        currentPage = "booking"
                    }
                )

                DashboardCard(
                    title = "📅 Event Board",
                    onClick = {
                        currentPage = "events"
                    }
                )

                DashboardCard(
                    title = "🛠 Maintenance Jar",
                    onClick = {
                        currentPage = "maintenance"
                    }
                )

                DashboardCard(
                    title = "📢 Complaint Box",
                    onClick = {
                        currentPage = "complaint"
                    }
                )

                DashboardCard(
                    title = "👨‍💼 Admin Panel",
                    onClick = {
                        currentPage = "admin"
                    }
                )

                DashboardCard(
                    title = "🚨 Emergency Alarm",
                    onClick = {

                        val intent = Intent(
                            AlarmClock.ACTION_SHOW_ALARMS
                        )

                        context.startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(20.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF203A43)
            )
        }
    }
}