package com.example.aiinterview

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.aiinterview.databinding.ActivityInterviewPrepBinding
import com.google.android.material.tabs.TabLayout

class InterviewPrepActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInterviewPrepBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityInterviewPrepBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { finish() }

        // Setup Tabs
        binding.tabLayout.apply {
            addTab(newTab().setText("Technical"))
            addTab(newTab().setText("HR"))
            addTab(newTab().setText("Behavioral"))
            getTabAt(0)?.select()
            showContainer(technical = true)

            addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
                override fun onTabSelected(tab: TabLayout.Tab) {
                    when (tab.position) {
                        0 -> showContainer(technical = true)
                        1 -> showContainer(hr = true)
                        2 -> showContainer(behavioral = true)
                    }
                }

                override fun onTabUnselected(tab: TabLayout.Tab) {}
                override fun onTabReselected(tab: TabLayout.Tab) {}
            })
        }

        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> {
                    toast("Home clicked")
                    true
                }
                R.id.menu_aptitude -> {
                    toast("Aptitude clicked")
                    true
                }
                R.id.menu_interview -> true
                R.id.menu_chatbot -> {
                    toast("Chatbot clicked")
                    true
                }
                else -> false
            }
        }

        // ==========================
        // ✅ Card Click Listeners
        // ==========================
        binding.apply {
            // Access the views inside the included layout
            incTechnicalCard.cardTechnicalQuestions.setOnClickListener {
                toast("Technical Questions clicked")
                // startActivity(Intent(this@InterviewPrepActivity, TechnicalQuestionsActivity::class.java))
            }

            incTechnicalCard.cardTips.setOnClickListener {
                toast("Tips for Technical Interviews clicked")
            }

            incTechnicalCard.cardMockInterview.setOnClickListener {
                toast("Schedule a Mock Interview clicked")
            }

            // For HR section (if similar XML include exists)
            incHrCard.cardTechnicalQuestions.setOnClickListener {
                toast("HR Questions clicked")
            }

            // For Behavioral section (if similar XML include exists)
            incBehavioralCard.cardTechnicalQuestions.setOnClickListener {
                toast("Behavioral Questions clicked")
            }
        }
    }

    private fun showContainer(
        technical: Boolean = false,
        hr: Boolean = false,
        behavioral: Boolean = false
    ) {
        binding.technicalContainer.visibility = if (technical) View.VISIBLE else View.GONE
        binding.hrContainer.visibility = if (hr) View.VISIBLE else View.GONE
        binding.behavioralContainer.visibility = if (behavioral) View.VISIBLE else View.GONE
    }

    private fun toast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
