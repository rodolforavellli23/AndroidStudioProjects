package com.example.helloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.helloworld.ui.theme.HelloWorldTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelloWorldTheme {
                // A Scaffold fills the screen and provides slots for top/bottom bars, FABs, etc.
                // We'll use a Surface for the main content area with a background color.
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFFFFFF) // White background
                ) {
                    AppContent(onCloseApp = { finishAndRemoveTask() })
                }
            }
        }
    }
}
@Composable
fun AppContent(modifier: Modifier = Modifier, onCloseApp: () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp), // Add some padding around the content
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "Hello World!",
            style = MaterialTheme.typography.titleLarge,
            color = Color(0xFF000000),
        )
        Button(
            onClick = onCloseApp,
            modifier = Modifier.padding(top = 20.dp), // Space between Text and Button
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEA1E1E), // Set the button's background/container color to Red
                contentColor = Color.White   // Optionally, set the text color to White for better contrast
            )
        ) {
            Text("Close App")
        }
        Spacer(modifier = Modifier.weight(1.2f))
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFC0BDBD) // Set preview background
@Composable
fun DefaultPreview() {
    HelloWorldTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFFFFFFF) // White background
        ) {
            AppContent(onCloseApp = {})
        }
    }
}
