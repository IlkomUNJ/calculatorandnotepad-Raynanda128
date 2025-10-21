package com.example.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun MenuScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Pilih Aplikasi", fontSize = 24.sp, modifier = Modifier.padding(bottom = 32.dp))

        Button(onClick = { navController.navigate("calculator_screen") }) {
            Text(text = "Kalkulator Scientific")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { navController.navigate("text_editor_screen") }) {
            Text(text = "Text Editor")
        }
    }
}