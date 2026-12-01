package com.evently.app.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evently.app.data.Repository
import com.evently.app.ui.GradientButton
import com.evently.app.ui.theme.*

@Composable
fun DetailsScreen(id: Int, onBack: () -> Unit) {
    val e = Repository.events.first { it.id == id }
    val ctx = LocalContext.current
    var fav by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Column(Modifier.fillMaxWidth().background(HeaderGradient).padding(20.dp, 16.dp, 20.dp, 48.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) }
                Text("Détails de l'événement", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(16.dp))
            Text(e.category.uppercase(), color = Color(0xFFA5B4FC), letterSpacing = 2.sp, fontWeight = FontWeight.SemiBold)
            Text(e.title, color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold, lineHeight = 38.sp)
            Text(e.description, color = Color.White.copy(.85f), fontSize = 16.sp)
        }
        Column(Modifier.offset(y = (-24).dp).background(Color.White, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)).padding(20.dp)) {
            DetailRow(Icons.Outlined.CalendarMonth, "Date", e.date)
            DetailRow(Icons.Outlined.Schedule, "Heure", e.time)
            DetailRow(Icons.Outlined.Place, "Lieu", e.place)
            DetailRow(Icons.Outlined.Group, "Places disponibles", "${e.seats} places restantes")
            HorizontalDivider(Modifier.padding(vertical = 12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.background(VioletLight, RoundedCornerShape(50)).padding(14.dp, 6.dp)) {
                    Text(e.category.uppercase(), color = Violet, fontWeight = FontWeight.Bold)
                }
                Text("  •  Catégorie", color = TextGray, modifier = Modifier.weight(1f))
                Column(horizontalAlignment = Alignment.End) {
                    Text(if (e.price == 0) "Gratuit" else "${e.price} DT", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text("Prix", color = TextGray)
                }
            }
            Spacer(Modifier.height(20.dp))
            GradientButton("RÉSERVER UNE PLACE") {
                val ok = Repository.reserve(e)
                Toast.makeText(ctx, if (ok) "Réservation confirmée !" else "Déjà réservé ou complet", Toast.LENGTH_SHORT).show()
            }
            TextButton({ fav = !fav }, Modifier.align(Alignment.CenterHorizontally)) {
                Icon(if (fav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder, null, tint = Violet)
                Text(if (fav) "  Dans vos favoris" else "  Ajouter aux favoris", color = Violet, fontSize = 16.sp)
            }
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F3FF)), shape = RoundedCornerShape(20.dp)) {
                Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.VerifiedUser, null, tint = Violet, modifier = Modifier.size(36.dp))
                    Spacer(Modifier.width(14.dp))
                    Column { Text("Paiement sécurisé", fontWeight = FontWeight.Bold); Text("Vos données sont protégées.", color = TextGray) }
                }
            }
        }
    }
}

@Composable
private fun DetailRow(icon: ImageVector, label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Violet, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(16.dp))
        Column { Text(label, color = TextGray, fontSize = 14.sp); Text(value, fontSize = 18.sp) }
    }
}
