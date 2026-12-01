package com.example.minishopmanager

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class CartActivity : AppCompatActivity() {
    private lateinit var content: LinearLayout
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); build() }
    private fun build() {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(Color.rgb(247,249,252)); setPadding(Ui.dp(this@CartActivity, 20), Ui.dp(this@CartActivity, 20), Ui.dp(this@CartActivity, 20), 0) }
        root.addView(Ui.text(this, "Mon panier", 32f, Color.rgb(16,26,53), true).apply { Ui.margin(this, bottom = 18) })
        val scroll = ScrollView(this); content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }; scroll.addView(content); root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        val pay = Ui.button(this, "Passer au paiement  →", true); root.addView(pay, LinearLayout.LayoutParams(-1, Ui.dp(this, 56)).apply { bottomMargin = Ui.dp(this@CartActivity, 12) }); pay.setOnClickListener { startActivity(Intent(this, PaymentActivity::class.java)) }
        setContentView(root); render()
    }
    private fun render() {
        content.removeAllViews()
        CartStore.entries().forEach { (product, quantity) ->
            val row = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL; setPadding(Ui.dp(this@CartActivity, 10), Ui.dp(this@CartActivity, 10), Ui.dp(this@CartActivity, 10), Ui.dp(this@CartActivity, 10)); background = Ui.rounded(Color.WHITE, Ui.dp(this@CartActivity, 16)); Ui.margin(this, bottom = 10) }
            val image = ImageView(this).apply { setImageResource(resources.getIdentifier(product.image, "drawable", packageName).takeIf { it != 0 } ?: R.drawable.telephone); scaleType = ImageView.ScaleType.CENTER_INSIDE }
            row.addView(image, LinearLayout.LayoutParams(Ui.dp(this, 82), Ui.dp(this, 82)))
            val details = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(Ui.dp(this@CartActivity, 12), 0, 0, 0) }
            details.addView(Ui.text(this, product.nom, 16f, Color.rgb(16,26,53), true)); details.addView(Ui.text(this, String.format(Locale.FRANCE, "%,.2f €", product.prix), 15f, Color.rgb(16,26,53)).apply { Ui.margin(this, top = 5) })
            val controls = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }; val minus = Ui.button(this, "−", false); val count = Ui.text(this, quantity.toString(), 16f, Color.rgb(16,26,53), true).apply { gravity = Gravity.CENTER }; val plus = Ui.button(this, "+", true); controls.addView(minus, LinearLayout.LayoutParams(Ui.dp(this, 42), Ui.dp(this, 40))); controls.addView(count, LinearLayout.LayoutParams(Ui.dp(this, 34), Ui.dp(this, 40))); controls.addView(plus, LinearLayout.LayoutParams(Ui.dp(this, 42), Ui.dp(this, 40))); details.addView(controls.apply { Ui.margin(this, top = 8) })
            row.addView(details, LinearLayout.LayoutParams(0, -2, 1f)); minus.setOnClickListener { CartStore.remove(product); render() }; plus.setOnClickListener { CartStore.add(product); render() }
            content.addView(row)
        }
        val summary = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(Ui.dp(this@CartActivity, 16), Ui.dp(this@CartActivity, 14), Ui.dp(this@CartActivity, 16), Ui.dp(this@CartActivity, 14)); background = Ui.rounded(Color.WHITE, Ui.dp(this@CartActivity, 16)); Ui.margin(this, top = 12, bottom = 18) }
        val subtotal = CartStore.subtotal(); val total = subtotal + if (subtotal > 0) 4.99 else 0.0
        summary.addView(Ui.text(this, String.format(Locale.FRANCE, "Sous-total                         %,.2f €", subtotal), 16f, Color.rgb(102,112,133))); summary.addView(Ui.text(this, String.format(Locale.FRANCE, "Livraison                            %,.2f €", if (subtotal > 0) 4.99 else 0.0), 16f, Color.rgb(102,112,133)).apply { Ui.margin(this, top = 12) }); summary.addView(Ui.text(this, String.format(Locale.FRANCE, "Total                                  %,.2f €", total), 20f, Color.rgb(16,26,53), true).apply { Ui.margin(this, top = 16) }); content.addView(summary)
    }
}
