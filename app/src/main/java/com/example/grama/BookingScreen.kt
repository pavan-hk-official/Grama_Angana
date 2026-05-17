package com.example.grama

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BookingScreen() {

    var isLoggedIn by remember { mutableStateOf(false) }

    if (isLoggedIn) {

        HomeScreen()

    } else {

        LoginPage(
            onLoginSuccess = {
                isLoggedIn = true
            }
        )
    }
}

@Composable
fun LoginPage(
    onLoginSuccess: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2E7D32))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Grama",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Community Hall Management",
            color = Color.White,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = {
                Text("Email")
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = {
                Text("Password")
            }
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                onLoginSuccess()
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            )

        ) {

            Text(
                text = "Login",
                color = Color(0xFF2E7D32)
            )
        }
    }
}