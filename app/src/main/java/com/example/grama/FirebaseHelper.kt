package com.example.grama

import com.google.firebase.database.FirebaseDatabase

object FirebaseHelper {

    private val database = FirebaseDatabase.getInstance()
    private val ref = database.getReference("bookings")

    fun addBooking(name: String, hall: String, date: String) {
        val id = ref.push().key!!

        val booking = mapOf(
            "id" to id,
            "name" to name,
            "hall" to hall,
            "date" to date
        )

        ref.child(id).setValue(booking)
    }
}