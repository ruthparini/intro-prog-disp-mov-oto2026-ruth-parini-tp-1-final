/* RUTH PARINI */
package com.example.registrolibros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.registrolibros.ui.theme.RegistroLibrosTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RegistroLibrosTheme {
                BookScreen()
            }
        }
    }
}