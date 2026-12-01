package com.evently.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evently.app.data.Event
import com.evently.app.ui.theme.*

@Composable
fun GradientButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(56.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues()
    ) {
        Box(Modifier.fillMaxSize().background(ButtonGradient), contentAlignment = Alignment.Center) {
            Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, letterSpacing = 1.sp)
        }
    }
}

/** Image d'événement (placeholder dégradé + emoji). Remplacez par Image(painterResource(...)). */
@Composable
fun EventImage(event: Event, modifier: Modifier = Modifier) {
    Box(
        modifier.clip(RoundedCornerShape(16.dp))
            .background(Brush.linearGradient(listOf(event.color, NavyDark))),
        contentAlignment = Alignment.Center
    ) { Text(event.emoji, fontSize = 40.sp) }
}

@Composable
fun Chip(text: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (selected) Violet else VioletLight,
    ) {
        Text(text, Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
            color = if (selected) Color.White else TextDark, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun PriceBadge(price: Int) {
    val free = price == 0
    Box(Modifier.clip(CircleShape).background(if (free) GreenLight else RedLight).padding(horizontal = 14.dp, vertical = 6.dp)) {
        Text(if (free) "Gratuit" else "$price DT", color = if (free) Green else Red, fontWeight = FontWeight.SemiBold)
    }
}
