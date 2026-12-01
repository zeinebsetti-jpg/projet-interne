package com.evently.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.evently.app.data.Repository
import com.evently.app.ui.*
import com.evently.app.ui.theme.*

@Composable
fun EventsScreen(nav: NavController) {
    var query by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("Tous") }
    val filters = listOf("Tous", "Conférence", "Formation", "Sport", "Atelier", "Autre")
    val list = Repository.events.filter {
        (filter == "Tous" || it.category == filter) && it.title.contains(query, ignoreCase = true)
    }
    Column(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxWidth().background(HeaderGradient).padding(24.dp, 28.dp, 24.dp, 40.dp)) {
            Text("Evently", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Organisons vos moments", color = Color.White.copy(.8f))
            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Événements", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Icon(Icons.Filled.Notifications, null, tint = Color.White)
            }
        }
        Column(Modifier.offset(y = (-20).dp).background(Bg, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)).padding(16.dp)) {
            OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(),
                placeholder = { Text("Rechercher un événement") },
                leadingIcon = { Icon(Icons.Outlined.Search, null) },
                shape = RoundedCornerShape(50), singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White))
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 14.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                filters.forEach { f -> Chip(f, f == filter) { filter = f } }
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                items(list, key = { it.id }) { e ->
                    Card(onClick = { nav.navigate("details/${e.id}") }, shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                        Row(Modifier.padding(12.dp)) {
                            EventImage(e, Modifier.size(130.dp, 100.dp))
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(e.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                InfoLine(Icons.Outlined.CalendarMonth, "${e.date} • ${e.place}")
                                Spacer(Modifier.height(6.dp))
                                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) { PriceBadge(e.price) }
                            }
                        }
                    }
                }
                if (list.isEmpty()) item { Text("Aucun événement trouvé", color = TextGray) }
            }
        }
    }
}
