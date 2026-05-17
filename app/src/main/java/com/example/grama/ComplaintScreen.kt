package com.example.grama

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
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
fun ComplaintScreen(
    onBack: () -> Unit
) {

    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var complaint by remember { mutableStateOf("") }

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
            .verticalScroll(rememberScrollState())
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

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
                    tint = Color.White
                )
            }

            Text(
                text = "Complaint Box",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            shape = RoundedCornerShape(25.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1E1E1E)
            )
        ) {

            Column(
                modifier = Modifier.padding(24.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "📢",
                    fontSize = 60.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Report Village Issues",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Help improve the community by reporting problems.",
                    fontSize = 15.sp,
                    color = Color.LightGray
                )

                Spacer(modifier = Modifier.height(30.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                    },

                    label = {
                        Text("Your Name")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(15.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = complaint,
                    onValueChange = {
                        complaint = it
                    },

                    label = {
                        Text("Enter Complaint")
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),

                    shape = RoundedCornerShape(15.dp)
                )

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    onClick = {

                        if (name.isEmpty() || complaint.isEmpty()) {

                            Toast.makeText(
                                context,
                                "Please fill all fields",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else {

                            Toast.makeText(
                                context,
                                "Complaint Submitted Successfully",
                                Toast.LENGTH_SHORT
                            ).show()

                            name = ""
                            complaint = ""
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),

                    shape = RoundedCornerShape(15.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF9800)
                    )
                ) {

                    Text(
                        text = "Submit Complaint",
                        fontSize = 18.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}