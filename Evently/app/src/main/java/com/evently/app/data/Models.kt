package com.evently.app.data

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color

data class Event(
    val id: Int,
    val title: String,
    val description: String,
    val date: String,
    val time: String,
    val place: String,
    val category: String,
    val price: Int,          // 0 = Gratuit
    var seats: Int,
    val emoji: String,
    val color: Color
)

enum class ReservationStatus(val label: String) { CONFIRMED("Confirmée"), PENDING("En attente"), CANCELLED("Annulée") }

data class Reservation(val id: Int, val event: Event, val status: ReservationStatus, val past: Boolean = false)

/** Stockage en mémoire (remplacez par Room ou une API plus tard). */
object Repository {
    val events = mutableStateListOf(
        Event(1, "Journée technologique", "Conférences et démos autour des nouvelles technologies.",
            "15 décembre 2026", "09:00", "ISET'COM", "Conférence", 0, 120, "🎤", Color(0xFF4338CA)),
        Event(2, "Formation Android avec Kotlin", "Apprenez à créer des applications Android avec Kotlin.",
            "20 décembre 2026", "10:00", "Salle A12", "Formation", 30, 25, "🤖", Color(0xFF7C3AED)),
        Event(3, "Tournoi de football", "Tournoi inter-classes ouvert à tous les étudiants.",
            "22 décembre 2026", "14:00", "Terrain universitaire", "Sport", 0, 60, "⚽", Color(0xFF16A34A)),
    )
    val reservations = mutableStateListOf(
        Reservation(1, events[1], ReservationStatus.CONFIRMED),
        Reservation(2, events[0], ReservationStatus.CONFIRMED),
    )
    var userName = "Asma"

    fun event(id: Int) = events.first { it.id == id }

    fun addEvent(e: Event) { events.add(e.copy(id = (events.maxOfOrNull { it.id } ?: 0) + 1)) }

    fun reserve(e: Event): Boolean {
        if (e.seats <= 0 || reservations.any { it.event.id == e.id && it.status != ReservationStatus.CANCELLED }) return false
        val i = events.indexOfFirst { it.id == e.id }
        events[i] = e.copy(seats = e.seats - 1)
        reservations.add(Reservation((reservations.maxOfOrNull { it.id } ?: 0) + 1, events[i], ReservationStatus.CONFIRMED))
        return true
    }

    fun cancel(r: Reservation) {
        val i = reservations.indexOf(r)
        if (i >= 0) reservations[i] = r.copy(status = ReservationStatus.CANCELLED)
    }
}
