package com.example.aiinterview

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aiinterview.adapters.QuickAccessAdapter
import com.example.aiinterview.databinding.ActivityHomeBinding
import com.example.aiinterview.models.QuickAccessItem

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var quickAccessAdapter: QuickAccessAdapter
    private val quickAccessItems = mutableListOf<QuickAccessItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // -------- Bottom Navigation --------
        binding.bottomNav.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.menu_home -> true

                R.id.menu_aptitude -> {
                    startActivity(Intent(this, AptitudeTestsActivity::class.java))
                    true
                }

                R.id.menu_interview -> {
                    startActivity(Intent(this, InterviewPrepActivity::class.java))
                    true
                }

                R.id.menu_chatbot -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }

                else -> false
            }
        }

        // -------- RecyclerView Setup --------
        quickAccessAdapter = QuickAccessAdapter(quickAccessItems) { item ->
            when (item.smallTitle) {
                "Aptitude Test" -> startActivity(Intent(this, AptitudeTestsActivity::class.java))
                "Interview Prep" -> startActivity(Intent(this, InterviewPrepActivity::class.java))
                else -> Toast.makeText(this, "Clicked: ${item.boldTitle}", Toast.LENGTH_SHORT).show()
            }
        }

        binding.rvQuickAccess.apply {
            layoutManager = LinearLayoutManager(this@HomeActivity, LinearLayoutManager.HORIZONTAL, false)
            adapter = quickAccessAdapter
        }

        // -------- Buttons --------
        binding.btnStartChat.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        binding.btnSettings.setOnClickListener {
            startActivity(Intent(this, Profile::class.java))
        }

        // -------- Load Data --------
        loadQuickAccessItems()
        updateUsername("John Doe")
        updateProgress(6, 10, 8, 10)
    }

    private fun loadQuickAccessItems() {
        quickAccessItems.clear()
        quickAccessItems.add(
            QuickAccessItem(
                smallTitle = "Aptitude Test",
                boldTitle = "Assess Your Skills",
                subtitle = "Gauge your strengths and weaknesses.",
                imageRes = R.drawable.ic_aptitude
            )
        )
        quickAccessItems.add(
            QuickAccessItem(
                smallTitle = "Interview Prep",
                boldTitle = "Master Your Interviews",
                subtitle = "Mock Q&A and behavioral prep.",
                imageRes = R.drawable.ic_interview
            )
        )
        quickAccessItems.add(
            QuickAccessItem(
                smallTitle = "AI Practice",
                boldTitle = "Chat With AI",
                subtitle = "Get instant interview feedback.",
                imageRes = R.drawable.ic_chatbot_white
            )
        )
        quickAccessAdapter.notifyDataSetChanged()
    }

    private fun updateUsername(name: String) {
        binding.tvUserName.text = name
    }

    private fun updateProgress(techCurrent: Int, techMax: Int, behavioralCurrent: Int, behavioralMax: Int) {
        val techPercent = (techCurrent * 100) / (if (techMax == 0) 1 else techMax)
        val behPercent = (behavioralCurrent * 100) / (if (behavioralMax == 0) 1 else behavioralMax)

        binding.progTech.progress = techPercent
        binding.tvTechScore.text = "$techCurrent/$techMax"

        binding.progBehavioral.progress = behPercent
        binding.tvBehavioralScore.text = "$behavioralCurrent/$behavioralMax"
    }
}
