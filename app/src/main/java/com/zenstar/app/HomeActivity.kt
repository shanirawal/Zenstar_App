package com.zenstar.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        auth = FirebaseAuth.getInstance()

        // Logout button
        findViewById<Button>(R.id.buttonLogout).setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Personality Traits
        findViewById<Button>(R.id.buttonCalculatePersonality).setOnClickListener {
            calculatePersonality()
        }

        // Chaldean Numerology
        findViewById<Button>(R.id.buttonCalculateNumerology).setOnClickListener {
            calculateNumerology()
        }

        // Planetary Allies
        findViewById<Button>(R.id.buttonCalculatePlanetary).setOnClickListener {
            calculatePlanetaryAllies()
        }
    }

    private fun calculatePersonality() {
        val result = "You are intuitive, creative, and deeply connected to cosmic energies."
        findViewById<TextView>(R.id.textViewPersonality).text = result
        Toast.makeText(this, "Personality calculated!", Toast.LENGTH_SHORT).show()
    }

    private fun calculateNumerology() {
        val result = "Your Life Path Number is 7 — Seeker of truth and wisdom."
        findViewById<TextView>(R.id.textViewNumerology).text = result
        Toast.makeText(this, "Numerology calculated!", Toast.LENGTH_SHORT).show()
    }

    private fun calculatePlanetaryAllies() {
        val result = "Your allies: Jupiter (wisdom), Neptune (intuition), Venus (love)."
        findViewById<TextView>(R.id.textViewPlanetary).text = result
        Toast.makeText(this, "Planetary allies revealed!", Toast.LENGTH_SHORT).show()
    }
}