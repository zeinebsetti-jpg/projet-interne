package com.evently.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.evently.app.data.*
import com.evently.app.ui.*
import com.evently.app.ui.theme.*

@Composable
fun HomeScreen(nav: NavController) {
    val next = Repository.events.firstOrNull()
    val activeRes = Repository.reservations.count { it.status != ReservationStatus.CANCELLED }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Column(Modifier.fillMaxWidth().background(HeaderGradient).padding(24.dp, 32.dp, 24.dp, 48.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Bonjour, ${Repository.userName} !", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                    Text("Que voulez-vous faire ?", color = Color.White.copy(.8f), fontSize = 16.sp)
                }
                Icon(Icons.Default.Notifications, null, tint = Color.White)
            }
        }
        Column(Modifier.offset(y = (-24).dp).background(Bg, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)).padding(20.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionCard("Créer un événement", Icons.Default.EditCalendar, Modifier.weight(1f)) { nav.navigate("add") }
                ActionCard("Inviter des participants", Icons.Default.Group, Modifier.weight(1f)) {}
            }
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(Repository.events.size, "Événements", Modifier.weight(1f))
                StatCard(activeRes, "Réservations", Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Prochain événement", fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                TextButton({ nav.navigate("events") }) { Text("Voir tout", color = Violet, fontSize = 16.sp) }
            }
            next?.let { e ->
                Card(onClick = { nav.navigate("details/${e.id}") }, shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Row(Modifier.padding(14.dp)) {
                        EventImage(e, Modifier.size(120.dp))
                        Spacer(Modifier.width(14.dp))
                        Column {
                            Text(e.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(e.description, color = TextGray, fontSize = 14.sp, maxLines = 2)
                            Spacer(Modifier.height(6.dp))
                            InfoLine(Icons.Outlined.CalendarMonth, "${e.date} • ${e.time}")
                            InfoLine(Icons.Outlined.Place, e.place)
                        }
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
            GradientButton("VOIR LES ÉVÉNEMENTS") { nav.navigate("events") }
        }
    }
}

@Composable
private fun ActionCard(title: String, icon: ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = modifier.height(96.dp), shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
        Row(Modifier.fillMaxSize().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(44.dp).background(ButtonGradient, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Color.White)
            }
            Spacer(Modifier.width(10.dp))
            Text(title, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = TextGray)
        }
    }
}

@Composable
private fun StatCard(n: Int, label: String, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)) {
        Column(Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text("$n", fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp)); Text(label, color = TextGray, fontSize = 16.sp)
            }
            Icon(Icons.Default.TrendingUp, null, tint = Green)
        }
    }
}

@Composable
fun InfoLine(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
        Icon(icon, null, tint = TextGray, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp)); Text(text, color = TextGray, fontSize = 14.sp)
    }
}
