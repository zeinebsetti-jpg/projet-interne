package com.example.minishopmanager

data class Product(
    val nom: String,
    val image: String,
    val prix: Double,
    val categorie: String,
    val stockFaible: Boolean = false
)
