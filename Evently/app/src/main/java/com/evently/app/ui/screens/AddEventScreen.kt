package com.evently.app.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evently.app.data.Event
import com.evently.app.data.Repository
import com.evently.app.ui.*
import com.evently.app.ui.theme.*
import java.util.Calendar
import androidx.compose.foundation.layout.ExperimentalLayoutApi


private val months = listOf("janvier","février","mars","avril","mai","juin","juillet","août","septembre","octobre","novembre","décembre")
private val emojis = mapOf("Formation" to "🎓", "Conférence" to "🎤", "Atelier" to "💡", "Sport" to "⚽", "Autre" to "📌")

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalLayoutApi::class
)
@Composable
fun AddEventScreen(onBack: () -> Unit, onDone: () -> Unit) {
    val ctx = LocalContext.current
    var title by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var place by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Formation") }
    var price by remember { mutableStateOf("") }
    var seats by remember { mutableStateOf("") }
    val cal = Calendar.getInstance()

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        TopAppBar(title = { Text("Ajouter un événement", fontWeight = FontWeight.SemiBold) },
            navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } })
        Column(Modifier.fillMaxWidth().background(HeaderGradient).padding(24.dp)) {
            Text("Evently", color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold)
            Text("ORGANISEZ VOS ÉVÉNEMENTS\nPARTICIPEZ À LA VIE ÉTUDIANTE", color = Color.White.copy(.8f), letterSpacing = 2.sp, fontSize = 12.sp)
        }
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Field("Titre de l'événement", title, { title = it })
            Field("Description", desc, { desc = it }, singleLine = false)
            Field("Date", date, {}, readOnly = true, icon = Icons.Outlined.CalendarMonth) {
                DatePickerDialog(ctx, { _, y, m, d -> date = "$d ${months[m]} $y" },
                    cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
            }
            Field("Heure", time, {}, readOnly = true, icon = Icons.Outlined.Schedule) {
                TimePickerDialog(ctx, { _, h, min -> time = "%02d:%02d".format(h, min) }, 9, 0, true).show()
            }
            Field("Lieu", place, { place = it }, icon = Icons.Outlined.Place)
            Text("Catégorie", fontWeight = FontWeight.SemiBold)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                emojis.keys.forEach { c -> Chip("${emojis[c]} $c", c == category) { category = c } }
            }
            Field("Prix (DT, 0 = gratuit)", price, { price = it.filter(Char::isDigit) }, number = true)
            Field("Nombre de places", seats, { seats = it.filter(Char::isDigit) }, number = true)
            Spacer(Modifier.height(8.dp))
            GradientButton("PUBLIER L'ÉVÉNEMENT  →") {
                if (title.isBlank() || date.isBlank() || time.isBlank() || place.isBlank() || seats.isBlank()) {
                    Toast.makeText(ctx, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                } else {
                    Repository.addEvent(Event(0, title, desc, date, time, place, category,
                        price.toIntOrNull() ?: 0, seats.toInt(), emojis[category] ?: "📌", Violet))
                    Toast.makeText(ctx, "Événement publié !", Toast.LENGTH_SHORT).show()
                    onDone()
                }
            }
        }
    }
}

@Composable
private fun Field(
    label: String, value: String, onChange: (String) -> Unit,
    singleLine: Boolean = true, readOnly: Boolean = false, number: Boolean = false,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null, onIconClick: (() -> Unit)? = null
) {
    Text(label, fontWeight = FontWeight.SemiBold)
    OutlinedTextField(
        value, onChange, Modifier.fillMaxWidth().then(if (!singleLine) Modifier.height(100.dp) else Modifier),
        singleLine = singleLine, readOnly = readOnly, shape = RoundedCornerShape(12.dp),
        keyboardOptions = if (number) KeyboardOptions(keyboardType = KeyboardType.Number) else KeyboardOptions.Default,
        trailingIcon = icon?.let { { IconButton({ onIconClick?.invoke() }) { Icon(it, null) } } },
        colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White)
    )
}
