package com.evently.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evently.app.data.*
import com.evently.app.ui.*
import com.evently.app.ui.theme.*

@Composable
fun ReservationsScreen() {
    var past by remember { mutableStateOf(false) }
    var status by remember { mutableStateOf<ReservationStatus?>(null) }
    val list = Repository.reservations.filter { it.past == past && (status == null || it.status == status) }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Evently", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Navy, modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(Modifier.height(16.dp))
        Text("Mes réservations", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Seg("À venir", !past, Modifier.weight(1f)) { past = false }
            Seg("Passées", past, Modifier.weight(1f)) { past = true }
        }
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 14.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("Toutes", status == null) { status = null }
            ReservationStatus.entries.forEach { s -> Chip(s.label + "s", status == s) { status = s } }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            items(list, key = { it.id }) { r ->
                Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)) {
                    Row(Modifier.padding(14.dp)) {
                        EventImage(r.event, Modifier.size(110.dp, 120.dp))
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(r.event.title, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                            StatusBadge(r.status)
                            InfoLine(Icons.Outlined.CalendarMonth, r.event.date)
                            InfoLine(Icons.Outlined.Place, r.event.place)
                            if (r.status != ReservationStatus.CANCELLED && !r.past) {
                                OutlinedButton({ Repository.cancel(r) }, border = BorderStroke(1.5.dp, Red), shape = RoundedCornerShape(50)) {
                                    Text("ANNULER", color = Red, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
            if (list.isEmpty()) item { Text("Aucune réservation", color = TextGray) }
        }
    }
}

@Composable
private fun Seg(text: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Surface(onClick = onClick, modifier = modifier.height(50.dp), shape = RoundedCornerShape(50), color = if (selected) Color.Transparent else VioletLight) {
        Box(Modifier.fillMaxSize().then(if (selected) Modifier.background(ButtonGradient) else Modifier), contentAlignment = Alignment.Center) {
            Text(text, color = if (selected) Color.White else TextDark, fontSize = 18.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun StatusBadge(s: ReservationStatus) {
    val (bg, fg) = when (s) {
        ReservationStatus.CONFIRMED -> GreenLight to Green
        ReservationStatus.PENDING -> Color(0xFFFEF3C7) to Color(0xFFB45309)
        ReservationStatus.CANCELLED -> RedLight to Red
    }
    Row(Modifier.padding(vertical = 4.dp).background(bg, RoundedCornerShape(50)).padding(10.dp, 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Filled.CheckCircle, null, tint = fg, modifier = Modifier.size(16.dp))
        Text(" ${s.label}", color = fg, fontSize = 13.sp)
    }
}
