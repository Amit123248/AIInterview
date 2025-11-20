package com.example.aiinterview

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class VerbalQuizActivity : AppCompatActivity() {
    private lateinit var viewPager: ViewPager2
    private lateinit var tvProgress: TextView
    private lateinit var btnSubmit: Button
    private lateinit var adapter: VerbalPagerAdapter
    private val questions = mutableListOf<Question>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verbal_quiz)

        tvProgress = findViewById(R.id.tvProgress)
        btnSubmit = findViewById(R.id.btnSubmit)
        viewPager = findViewById(R.id.viewPager)

        loadQuestions()

        adapter = VerbalPagerAdapter(questions) { _, _ ->
            // update progress each time user selects an option
            updateProgress()
        }
        viewPager.adapter = adapter

        updateProgress()

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                tvProgress.text = "Question ${position + 1} / ${questions.size}"
            }
        })

        btnSubmit.setOnClickListener {
            showScore()
        }
    }

    private fun loadQuestions() {
        // 10 verbal reasoning questions — change phrasing as needed.
        questions.add(
            Question(
                id = 1,
                text = "1. Choose the word that is most similar in meaning to 'Abate'.",
                options = listOf("Intensify", "Decrease", "Confuse", "Delay"),
                correctIndex = 1
            )
        )
        questions.add(
            Question(
                id = 2,
                text = "2. Which of the following best completes the analogy: 'Book is to Reading as Fork is to ___.'.",
                options = listOf("Drawing", "Eating", "Writing", "Talking"),
                correctIndex = 1
            )
        )
        questions.add(
            Question(
                id = 3,
                text = "3. Choose the correct word to complete the sentence: 'Her explanation was ___ and easy to understand.'",
                options = listOf("obscure", "lucid", "turbid", "arcane"),
                correctIndex = 1
            )
        )
        questions.add(
            Question(
                id = 4,
                text = "4. Which word is the odd one out?",
                options = listOf("Apple", "Banana", "Carrot", "Grapes"),
                correctIndex = 2
            )
        )
        questions.add(
            Question(
                id = 5,
                text = "5. Choose the best antonym for 'Imminent'.",
                options = listOf("Upcoming", "Remote", "Immediate", "Pending"),
                correctIndex = 1
            )
        )
        questions.add(
            Question(
                id = 6,
                text = "6. Find the correctly spelled word.",
                options = listOf("Recieve", "Receive", "Recieive", "Receeve"),
                correctIndex = 1
            )
        )
        questions.add(
            Question(
                id = 7,
                text = "7. Choose the option that completes the sentence: 'If she had left earlier, she ___ the train.'",
                options = listOf("will catch", "would catch", "would have caught", "had caught"),
                correctIndex = 2
            )
        )
        questions.add(
            Question(
                id = 8,
                text = "8. Which sentence is grammatically correct?",
                options = listOf(
                    "He don't like apples.",
                    "He doesn't likes apples.",
                    "He doesn't like apples.",
                    "He not likes apples."
                ),
                correctIndex = 2
            )
        )
        questions.add(
            Question(
                id = 9,
                text = "9. Choose the word that best fits: 'Her ___ for detail made the project outstanding.'",
                options = listOf("indifference", "aptitude", "attention", "neglect"),
                correctIndex = 2
            )
        )
        questions.add(
            Question(
                id = 10,
                text = "10. Rearrange the words to make a sensible sentence: 'every / customer / the / store / was / satisfied'",
                options = listOf(
                    "The store every customer was satisfied",
                    "Every customer was satisfied the store",
                    "Every customer in the store was satisfied",
                    "Satisfied was every customer the store"
                ),
                correctIndex = 2
            )
        )
    }

    private fun updateProgress() {
        val answered = questions.count { it.selectedIndex != -1 }
        // guard against viewPager not initialized (shouldn't happen here)
        val current = if (::viewPager.isInitialized) viewPager.currentItem + 1 else 1
        tvProgress.text = "Question $current / ${questions.size}   •   Answered: $answered"
    }

    private fun showScore() {
        val correct = questions.count { it.selectedIndex == it.correctIndex }
        val total = questions.size

        val builder = AlertDialog.Builder(this)
            .setTitle("Your Score")
            .setMessage("You scored $correct out of $total.\n\nDo you want to review answers?")
            .setPositiveButton("Review") { _, _ ->
                // show first question with review highlights
                viewPager.currentItem = 0
                adapter.notifyDataSetChanged()
            }
            .setNegativeButton("Close", null)

        builder.show()
    }
}