package com.example.minishopmanager

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(Ui.dp(this@MainActivity, 24), Ui.dp(this@MainActivity, 28), Ui.dp(this@MainActivity, 24), Ui.dp(this@MainActivity, 24))
            setBackgroundColor(Color.rgb(247, 249, 252))
        }
        val scroll = ScrollView(this).apply { addView(root) }
        val logo = ImageView(this).apply { setImageResource(R.drawable.minishop_logo); scaleType = ImageView.ScaleType.CENTER_INSIDE }
        root.addView(logo, LinearLayout.LayoutParams(-1, Ui.dp(this, 150)))
        root.addView(Ui.text(this, "Minishop Manager", 30f, Color.rgb(16, 26, 53), true).apply { gravity = Gravity.CENTER })
        root.addView(Ui.text(this, getString(R.string.tagline), 16f, Color.rgb(102, 112, 133)).apply { gravity = Gravity.CENTER; Ui.margin(this, bottom = 42) })
        root.addView(Ui.text(this, "Connectez-vous", 34f, Color.rgb(16, 26, 53), true).apply { Ui.margin(this, bottom = 24) })
        val email = EditText(this).apply { hint = "Adresse e-mail"; inputType = 33; setPadding(Ui.dp(this@MainActivity, 16), 0, Ui.dp(this@MainActivity, 16), 0); background = Ui.rounded(Color.WHITE, Ui.dp(this@MainActivity, 14), Ui.dp(this@MainActivity, 1), Color.rgb(226,231,240)) }
        root.addView(email, LinearLayout.LayoutParams(-1, Ui.dp(this, 58)).apply { bottomMargin = Ui.dp(this@MainActivity, 16) })
        val password = EditText(this).apply { hint = "Mot de passe"; inputType = 129; setPadding(Ui.dp(this@MainActivity, 16), 0, Ui.dp(this@MainActivity, 16), 0); background = Ui.rounded(Color.WHITE, Ui.dp(this@MainActivity, 14), Ui.dp(this@MainActivity, 1), Color.rgb(226,231,240)) }
        root.addView(password, LinearLayout.LayoutParams(-1, Ui.dp(this, 58)).apply { bottomMargin = Ui.dp(this@MainActivity, 20) })
        val login = Ui.button(this, "Se connecter  →")
        root.addView(login, LinearLayout.LayoutParams(-1, Ui.dp(this, 56)).apply { bottomMargin = Ui.dp(this@MainActivity, 18) })
        root.addView(Ui.text(this, "Mot de passe oublié ?", 15f, Color.rgb(16, 26, 53)).apply { gravity = Gravity.CENTER; Ui.margin(this, bottom = 24) })
        val create = Ui.button(this, "Créer un compte", false)
        root.addView(create, LinearLayout.LayoutParams(-1, Ui.dp(this, 54)))
        login.setOnClickListener {
            if (email.text.toString().trim().isEmpty() || password.text.toString().trim().isEmpty()) {
                Toast.makeText(this, "Veuillez renseigner vos identifiants", Toast.LENGTH_SHORT).show()
            } else startActivity(Intent(this, ProfileActivity::class.java))
        }
        setContentView(scroll)
    }
}
