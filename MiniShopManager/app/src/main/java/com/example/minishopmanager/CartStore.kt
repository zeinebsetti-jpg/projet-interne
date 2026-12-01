package com.example.minishopmanager

object CartStore {
    private val items = linkedMapOf<String, Pair<Product, Int>>()

    fun add(product: Product) {
        val current = items[product.nom]
        items[product.nom] = product to ((current?.second ?: 0) + 1)
    }

    fun remove(product: Product) {
        val current = items[product.nom] ?: return
        if (current.second <= 1) items.remove(product.nom)
        else items[product.nom] = product to (current.second - 1)
    }

    fun delete(product: Product) { items.remove(product.nom) }
    fun entries(): List<Pair<Product, Int>> = items.values.toList()
    fun count(): Int = items.values.sumOf { it.second }
    fun subtotal(): Double = items.values.sumOf { it.first.prix * it.second }
}
