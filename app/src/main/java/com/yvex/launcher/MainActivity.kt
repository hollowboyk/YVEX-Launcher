
package com.yvex.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                YvexHome()
            }
        }
    }
}

@Composable
fun YvexHome() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050505))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "YVEX",
            color = Color.White,
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 8.sp
        )

        Text(
            text = "BEYOND THE LIMITS",
            color = Color.Gray,
            fontSize = 11.sp,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(55.dp))

        Canvas(modifier = Modifier.size(230.dp)) {
            drawCircle(
                color = Color.White.copy(alpha = 0.8f),
                radius = size.minDimension * 0.37f,
                style = Stroke(width = 5.dp.toPx())
            )

            drawCircle(
                color = Color.Black,
                radius = size.minDimension * 0.29f
            )
        }

        Spacer(modifier = Modifier.height(55.dp))

        Text(
            text = "Seu universo Minecraft.",
            color = Color.White,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "O futuro começa aqui.",
            color = Color.Gray,
            fontSize = 13.sp
        )
    }
}
