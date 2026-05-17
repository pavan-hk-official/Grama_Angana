package com.example.grama

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class MaintenanceItem(
    val title: String,
    val collected: Int,
    val target: Int
)

@Composable
fun MaintenanceScreen(
    onBack: () -> Unit
) {

    val itemsList = listOf(

        MaintenanceItem("New Fan", 300, 500),
        MaintenanceItem("Plastic Chairs", 700, 1000),
        MaintenanceItem("Tube Light", 150, 300)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE8F5E9),
                        Color.White
                    )
                )
            )
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    onBack()
                }
            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color(0xFF2E7D32)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "🔧 Maintenance Jar",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Support village hall improvements",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(itemsList) { item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),

                    shape = RoundedCornerShape(20.dp),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    ),

                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.Build,
                                contentDescription = null,
                                tint = Color(0xFF2E7D32)
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = item.title,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(15.dp))

                        LinearProgressIndicator(
                            progress = {
                                item.collected.toFloat() / item.target.toFloat()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp),

                            color = Color(0xFF43A047),
                            trackColor = Color(0xFFC8E6C9)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "₹${item.collected} collected out of ₹${item.target}",
                            fontSize = 17.sp,
                            color = Color.DarkGray
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Thank you for supporting our community ❤️",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}