package com.evently.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.evently.app.ui.EventlyApp
import com.evently.app.ui.theme.EventlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EventlyTheme { EventlyApp() } }
    }
}
