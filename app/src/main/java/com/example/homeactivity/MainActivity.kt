package com.example.homeactivity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    val context = LocalContext.current
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = {
            // Inflate your XML layout
            val view = (context as Activity).layoutInflater.inflate(R.layout.activity_main, null)
            val etUsername = view.findViewById<EditText>(R.id.et_username)
            val btnLogin = view.findViewById<Button>(R.id.btn_login)
            val btnRegister = view.findViewById<TextView>(R.id.btn_register)

            btnLogin.setOnClickListener {
                val username = etUsername.text.toString()
                val intent = Intent(context, HomeActivity::class.java).apply {
                    putExtra("USERNAME", username)
                }
                context.startActivity(intent)
            }

            btnRegister.setOnClickListener {
                val intent = Intent(context, RegisterActivity::class.java)
                context.startActivity(intent)
            }
            view // Return the inflated view
        })
}