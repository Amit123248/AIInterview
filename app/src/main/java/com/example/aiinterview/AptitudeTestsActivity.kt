package com.example.aiinterview

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView

class AptitudeTestsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aptitude_tests)

        setupCategoryCards()
        setupBottomNavigation()
    }

    private fun setupCategoryCards() {
        val itemVerbal = findViewById<CardView>(R.id.itemVerbal)
        val itemNumerical = findViewById<CardView>(R.id.itemNumerical)
        val itemLogical = findViewById<CardView>(R.id.itemLogical)
        val itemSpatial = findViewById<CardView>(R.id.itemSpatial)

        // Verbal Reasoning
        itemVerbal.findViewById<TextView>(R.id.tvTitle).text = "Verbal Reasoning"
        itemVerbal.findViewById<TextView>(R.id.tvSubtitle).text = "Assess your language skills"
        itemVerbal.setOnClickListener {
            startActivity(Intent(this, VerbalQuizActivity::class.java)) // change to VerbalReasoningActivity later
        }

        // Numerical Reasoning
        itemNumerical.findViewById<TextView>(R.id.tvTitle).text = "Numerical Reasoning"
        itemNumerical.findViewById<TextView>(R.id.tvSubtitle).text = "Evaluate your mathematical abilities"

        // Logical Reasoning
        itemLogical.findViewById<TextView>(R.id.tvTitle).text = "Logical Reasoning"
        itemLogical.findViewById<TextView>(R.id.tvSubtitle).text = "Test your problem-solving skills"

        // Spatial Reasoning
        itemSpatial.findViewById<TextView>(R.id.tvTitle).text = "Spatial Reasoning"
        itemSpatial.findViewById<TextView>(R.id.tvSubtitle).text = "Measure your spatial awareness"
    }

    private fun setupBottomNavigation() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.menu_aptitude

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }

                R.id.menu_aptitude -> true // already here

                R.id.menu_interview -> {
                    startActivity(Intent(this, InterviewPrepActivity::class.java)) // change later if you have InterviewActivity
                    overridePendingTransition(0, 0)
                    true
                }

                R.id.menu_chatbot -> {
                    startActivity(Intent(this, Profile::class.java)) // change later to ChatbotActivity
                    overridePendingTransition(0, 0)
                    true
                }

                else -> false
            }
        }
    }
}
