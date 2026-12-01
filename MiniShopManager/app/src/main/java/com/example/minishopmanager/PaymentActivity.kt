package com.example.minishopmanager

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(Color.rgb(247,249,252)); setPadding(Ui.dp(this@PaymentActivity, 20), Ui.dp(this@PaymentActivity, 20), Ui.dp(this@PaymentActivity, 20), Ui.dp(this@PaymentActivity, 14)) }
        root.addView(Ui.text(this, "Paiement", 32f, Color.rgb(16,26,53), true).apply { Ui.margin(this, bottom = 18) })
        root.addView(section("Adresse de livraison", "123 Rue de Rivoli\n75001 Paris"))
        root.addView(section("Mode de paiement", "◉  Carte bancaire\n     •••• 4242\n\n＋  Ajouter une carte"))
        val summary = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(Ui.dp(this@PaymentActivity, 16), Ui.dp(this@PaymentActivity, 16), Ui.dp(this@PaymentActivity, 16), Ui.dp(this@PaymentActivity, 16)); background = Ui.rounded(Color.WHITE, Ui.dp(this@PaymentActivity, 16)); Ui.margin(this, bottom = 14) }
        summary.addView(Ui.text(this, "Résumé de la commande", 19f, Color.rgb(16,26,53), true))
        CartStore.entries().forEach { (product, quantity) -> summary.addView(Ui.text(this, "${product.nom}  ·  x$quantity", 15f, Color.rgb(102,112,133)).apply { Ui.margin(this, top = 10) }) }
        val total = CartStore.subtotal() + if (CartStore.subtotal() > 0) 4.99 else 0.0
        summary.addView(Ui.text(this, String.format(Locale.FRANCE, "Total à payer                 %,.2f €", total), 20f, Color.rgb(16,26,53), true).apply { Ui.margin(this, top = 18) })
        root.addView(summary)
        val pay = Ui.button(this, "Payer maintenant", true); root.addView(pay, LinearLayout.LayoutParams(-1, Ui.dp(this, 56))); root.addView(Ui.text(this, "🔒  Paiement sécurisé", 15f, Color.rgb(24,197,180)).apply { gravity = Gravity.CENTER; Ui.margin(this, top = 12) }); pay.setOnClickListener { Toast.makeText(this, "Paiement simulé avec succès", Toast.LENGTH_LONG).show() }
        setContentView(root)
    }
    private fun section(title: String, body: String): LinearLayout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(Ui.dp(this@PaymentActivity, 16), Ui.dp(this@PaymentActivity, 14), Ui.dp(this@PaymentActivity, 16), Ui.dp(this@PaymentActivity, 14)); background = Ui.rounded(Color.WHITE, Ui.dp(this@PaymentActivity, 16)); Ui.margin(this, bottom = 14); addView(Ui.text(this@PaymentActivity, title, 18f, Color.rgb(16,26,53), true)); addView(Ui.text(this@PaymentActivity, body, 16f, Color.rgb(16,26,53)).apply { Ui.margin(this, top = 10) }) }
}
