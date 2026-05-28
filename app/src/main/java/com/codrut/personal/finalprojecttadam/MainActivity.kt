package com.codrut.personal.finalprojecttadam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.codrut.personal.finalprojecttadam.ui.TadamApp
import com.codrut.personal.finalprojecttadam.ui.theme.Cream
import com.codrut.personal.finalprojecttadam.ui.theme.FinalProjectTADAMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinalProjectTADAMTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Cream,
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Cream)
                            .padding(innerPadding)
                    ) {
                        TadamApp()
                    }
                }
            }
        }
    }
}
