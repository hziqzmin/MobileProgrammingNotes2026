package com.example.dolldressupapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.dolldressupapp.ui.screens.HomeScreen
import com.example.dolldressupapp.ui.theme.DollDressUpAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i("Activity", "onCreate")
        enableEdgeToEdge()
        setContent {
            DollDressUpAppTheme {
                HomeScreen()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.i("Activity", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.i("Activity", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.i("Activity", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.i("Activity", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i("Activity", "onDestroy")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DollDressUpAppTheme {
        HomeScreen()
    }
}