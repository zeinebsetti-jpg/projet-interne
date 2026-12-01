package com.evently.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.evently.app.data.Repository
import com.evently.app.ui.GradientButton
import com.evently.app.ui.theme.*
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import com.evently.app.R
@Composable
fun LoginScreen(onLogin: () -> Unit) {
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var show by remember { mutableStateOf(false) }
    var remember by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().background(HeaderGradient).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(
                id = R.drawable.eventmanager_logo_icon
            ),
            contentDescription = "Logo EventManager",
            modifier = Modifier.size(145.dp),
            contentScale = ContentScale.Fit
        )
        Text("Evently", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Bold)
        Text("Organisez vos événements", color = Color.White.copy(.85f), fontSize = 18.sp)
        Spacer(Modifier.height(32.dp))
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(24.dp)) {
                Text("Nom d'utilisateur", fontWeight = FontWeight.SemiBold)
                OutlinedTextField(user, { user = it }, Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    placeholder = { Text("Entrez votre nom d'utilisateur") },
                    leadingIcon = { Icon(Icons.Default.Person, null) }, singleLine = true, shape = RoundedCornerShape(12.dp))
                Text("Mot de passe", fontWeight = FontWeight.SemiBold)
                OutlinedTextField(pass, { pass = it }, Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    placeholder = { Text("Entrez votre mot de passe") },
                    leadingIcon = { Icon(Icons.Default.Lock, null) },
                    trailingIcon = { IconButton({ show = !show }) {
                        Icon(if (show) Icons.Default.Visibility else Icons.Default.VisibilityOff, null) } },
                    visualTransformation = if (show) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true, shape = RoundedCornerShape(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(remember, { remember = it }); Text("Se souvenir de moi")
                }
                error?.let { Text(it, color = Red) }
                Spacer(Modifier.height(12.dp))
                GradientButton("CONNEXION") {
                    if (user.isBlank() || pass.length < 4) error = "Identifiants invalides (mot de passe ≥ 4 caractères)"
                    else { Repository.userName = user.trim(); onLogin() }
                }
            }
        }
        TextButton({}) { Text("Créer un compte", color = Color.White, fontSize = 18.sp) }
    }
}
