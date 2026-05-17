package com.example.grama

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class BookingRequest(
    val user: String,
    val purpose: String,
    var status: String = "Pending"
)

@Composable
fun AdminScreen(
    onBack: () -> Unit
) {

    val context = LocalContext.current

    var requests by remember {
        mutableStateOf(
            listOf(

                BookingRequest(
                    "Ravi",
                    "Sports Practice"
                ),

                BookingRequest(
                    "Anjali",
                    "Health Camp"
                ),

                BookingRequest(
                    "Manoj",
                    "Village Meeting"
                )
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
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
                    contentDescription = "Back"
                )
            }

            Text(
                text = "Admin Panel",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(requests.indices.toList()) { index ->

                val request = requests[index]

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = request.user,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = request.purpose,
                            fontSize = 18.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Status: ${request.status}",
                            fontSize = 16.sp,
                            color = when (request.status) {
                                "Approved" -> Color(0xFF2E7D32)
                                "Rejected" -> Color.Red
                                else -> Color.Gray
                            }
                        )

                        Spacer(modifier = Modifier.height(15.dp))

                        Row {

                            Button(
                                onClick = {

                                    val updatedList = requests.toMutableList()

                                    updatedList[index] =
                                        updatedList[index].copy(
                                            status = "Approved"
                                        )

                                    requests = updatedList

                                    Toast.makeText(
                                        context,
                                        "Booking Approved",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {

                                Text("Approve")
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            OutlinedButton(
                                onClick = {

                                    val updatedList = requests.toMutableList()

                                    updatedList[index] =
                                        updatedList[index].copy(
                                            status = "Rejected"
                                        )

                                    requests = updatedList

                                    Toast.makeText(
                                        context,
                                        "Booking Rejected",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {

                                Text("Reject")
                            }
                        }
                    }
                }
            }
        }
    }
}