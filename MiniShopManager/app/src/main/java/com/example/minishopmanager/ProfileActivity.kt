package com.example.minishopmanager

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject
import java.util.Locale

class ProfileActivity : AppCompatActivity() {
    private val products = ArrayList<Product>()
    private lateinit var list: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        products.addAll(readProducts())
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(Color.rgb(247,249,252)); setPadding(Ui.dp(this@ProfileActivity, 20), Ui.dp(this@ProfileActivity, 18), Ui.dp(this@ProfileActivity, 20), 0) }
        val header = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        val brand = ImageView(this).apply { setImageResource(R.drawable.minishop_logo); scaleType = ImageView.ScaleType.CENTER_INSIDE }
        header.addView(brand, LinearLayout.LayoutParams(Ui.dp(this, 76), Ui.dp(this, 58)))
        header.addView(Ui.text(this, "Minishop\nManager", 19f, Color.rgb(16,26,53), true), LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(Ui.text(this, "♧", 29f, Color.rgb(16,26,53)))
        root.addView(header)
        root.addView(Ui.text(this, "Catalogue", 32f, Color.rgb(16,26,53), true).apply { Ui.margin(this, top = 18) })
        root.addView(Ui.text(this, "Gérez vos produits et votre stock", 16f, Color.rgb(102,112,133)).apply { Ui.margin(this, bottom = 16) })
        val search = EditText(this).apply { hint = "Rechercher un produit"; setSingleLine(); setPadding(Ui.dp(this@ProfileActivity, 16), 0, Ui.dp(this@ProfileActivity, 16), 0); background = Ui.rounded(Color.WHITE, Ui.dp(this@ProfileActivity, 18), Ui.dp(this@ProfileActivity, 1), Color.rgb(226,231,240)) }
        root.addView(search, LinearLayout.LayoutParams(-1, Ui.dp(this, 54)).apply { bottomMargin = Ui.dp(this@ProfileActivity, 16) })
        root.addView(Ui.text(this, "Catégories", 18f, Color.rgb(16,26,53), true).apply { Ui.margin(this, bottom = 10) })
        root.addView(Ui.text(this, "Tous     Smartphones     Ordinateurs     Accessoires     ⚠ Stock faible", 14f, Color.rgb(23,105,232), true).apply { Ui.margin(this, bottom = 14) })
        val scroll = ScrollView(this)
        list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(list)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        val nav = LinearLayout(this).apply { gravity = Gravity.CENTER; setPadding(0, Ui.dp(this@ProfileActivity, 8), 0, Ui.dp(this@ProfileActivity, 12)) }
        val cart = Ui.button(this, "Panier (${CartStore.count()})", false)
        nav.addView(Ui.button(this, "Accueil", false), LinearLayout.LayoutParams(0, Ui.dp(this, 46), 1f))
        nav.addView(Ui.button(this, "Catalogue", true), LinearLayout.LayoutParams(0, Ui.dp(this, 46), 1f))
        nav.addView(cart, LinearLayout.LayoutParams(0, Ui.dp(this, 46), 1f))
        nav.addView(Ui.button(this, "Profil", false), LinearLayout.LayoutParams(0, Ui.dp(this, 46), 1f))
        root.addView(nav)
        cart.setOnClickListener { startActivity(android.content.Intent(this, CartActivity::class.java)) }
        search.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { render(s?.toString().orEmpty()) }
            override fun afterTextChanged(s: android.text.Editable?) = Unit
        })
        render("")
        setContentView(root)
    }

    private fun render(query: String) {
        list.removeAllViews()
        products.filter { it.nom.lowercase(Locale.getDefault()).contains(query.lowercase(Locale.getDefault())) }.forEach { product ->
            val card = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; setPadding(Ui.dp(this@ProfileActivity, 12), Ui.dp(this@ProfileActivity, 10), Ui.dp(this@ProfileActivity, 12), Ui.dp(this@ProfileActivity, 10)); background = Ui.rounded(Color.WHITE, Ui.dp(this@ProfileActivity, 18)); Ui.margin(this, bottom = 12) }
            val image = ImageView(this).apply { setImageResource(resources.getIdentifier(product.image, "drawable", packageName).takeIf { it != 0 } ?: R.drawable.telephone); scaleType = ImageView.ScaleType.CENTER_INSIDE; setBackgroundColor(Color.rgb(247,249,252)) }
            card.addView(image, LinearLayout.LayoutParams(Ui.dp(this, 104), Ui.dp(this, 104)))
            val info = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(Ui.dp(this@ProfileActivity, 14), 0, 0, 0) }
            info.addView(Ui.text(this, product.nom, 17f, Color.rgb(16,26,53), true))
            info.addView(Ui.text(this, if (product.stockFaible) "● Stock faible" else "● En stock", 13f, if (product.stockFaible) Color.rgb(217,45,69) else Color.rgb(23,145,105)).apply { Ui.margin(this, top = 5) })
            info.addView(Ui.text(this, String.format(Locale.FRANCE, "%,.2f €", product.prix), 19f, Color.rgb(23,105,232), true).apply { Ui.margin(this, top = 8) })
            card.addView(info, LinearLayout.LayoutParams(0, -2, 1f))
            val add = Ui.button(this, "+", true)
            card.addView(add, LinearLayout.LayoutParams(Ui.dp(this, 50), Ui.dp(this, 48)))
            add.setOnClickListener { CartStore.add(product); Toast.makeText(this, "${product.nom} ajouté au panier", Toast.LENGTH_SHORT).show() }
            list.addView(card)
        }
    }

    private fun readProducts(): List<Product> = try {
        val json = JSONObject(assets.open("produits.json").bufferedReader().use { it.readText() })
        val array = json.getJSONArray("produits")
        List(array.length()) { i -> array.getJSONObject(i).let { Product(it.getString("nom"), it.getString("image"), it.getDouble("prix"), it.getString("categorie"), it.optBoolean("stockFaible")) } }
    } catch (_: Exception) { emptyList() }
}
