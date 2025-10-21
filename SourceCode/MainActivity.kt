package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.calculator.ui.theme.CalculatorTheme

// ---> IMPORT YANG PERLU DITAMBAHKAN ADA DI SINI <---
import com.example.calculator.CalculatorScreen
import com.example.calculator.CalculatorViewModel
import com.example.calculator.MenuScreen
import com.example.calculator.TextEditorScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorTheme {
                val navController = rememberNavController()

                // NavHost berfungsi sebagai kontainer untuk semua layar
                NavHost(navController = navController, startDestination = "menu_screen") {

                    // Rute 1: Layar Menu
                    composable("menu_screen") {
                        MenuScreen(navController = navController)
                    }

                    // Rute 2: Layar Kalkulator
                    composable("calculator_screen") {
                        val viewModel = viewModel<CalculatorViewModel>()
                        CalculatorScreen(state = viewModel.state, onAction = viewModel::onAction)
                    }

                    // Rute 3: Layar Text Editor
                    composable("text_editor_screen") {
                        TextEditorScreen()
                    }
                }
            }
        }
    }
}