package com.example.aiinterview

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VerbalPagerAdapter(
    private val items: List<Question>,
    private val onAnswerSelected: (position: Int, selectedIndex: Int) -> Unit
) : RecyclerView.Adapter<VerbalPagerAdapter.VH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_verbal_question, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val q = items[position]
        holder.tvQuestion.text = q.text
        holder.rb1.text = q.options.getOrNull(0) ?: ""
        holder.rb2.text = q.options.getOrNull(1) ?: ""
        holder.rb3.text = q.options.getOrNull(2) ?: ""
        holder.rb4.text = q.options.getOrNull(3) ?: ""

        // Remove listener before changing check to avoid triggering callback
        holder.rgOptions.setOnCheckedChangeListener(null)

        // restore previous selection
        when (q.selectedIndex) {
            0 -> holder.rgOptions.check(holder.rb1.id)
            1 -> holder.rgOptions.check(holder.rb2.id)
            2 -> holder.rgOptions.check(holder.rb3.id)
            3 -> holder.rgOptions.check(holder.rb4.id)
            else -> holder.rgOptions.clearCheck()
        }

        // If reviewMode is on, color options: green for correct, red for wrong chosen
        if (q.reviewMode) {
            // reset colors first
            resetOptionColors(holder)
            val correct = q.correctIndex
            // color correct option green
            getRadioByIndex(holder, correct)?.setTextColor(Color.parseColor("#1B5E20")) // dark green
            // if user chose wrong, color chosen red
            if (q.selectedIndex != -1 && q.selectedIndex != correct) {
                getRadioByIndex(holder, q.selectedIndex)?.setTextColor(Color.parseColor("#B71C1C")) // dark red
            }
        } else {
            resetOptionColors(holder)
        }

        // listener to capture selection
        holder.rgOptions.setOnCheckedChangeListener { _, checkedId ->
            val selectedIndex = when (checkedId) {
                holder.rb1.id -> 0
                holder.rb2.id -> 1
                holder.rb3.id -> 2
                holder.rb4.id -> 3
                else -> -1
            }
            items[position].selectedIndex = selectedIndex
            onAnswerSelected(position, selectedIndex)
        }
    }

    override fun getItemCount(): Int = items.size

    private fun resetOptionColors(holder: VH) {
        // default text color (black/dark)
        val defaultColor = Color.parseColor("#212121")
        holder.rb1.setTextColor(defaultColor)
        holder.rb2.setTextColor(defaultColor)
        holder.rb3.setTextColor(defaultColor)
        holder.rb4.setTextColor(defaultColor)
    }

    private fun getRadioByIndex(holder: VH, index: Int): RadioButton? {
        return when (index) {
            0 -> holder.rb1
            1 -> holder.rb2
            2 -> holder.rb3
            3 -> holder.rb4
            else -> null
        }
    }

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvQuestion: TextView = itemView.findViewById(R.id.tvQuestion)
        val rgOptions: RadioGroup = itemView.findViewById(R.id.rgOptions)
        val rb1: RadioButton = itemView.findViewById(R.id.rb1)
        val rb2: RadioButton = itemView.findViewById(R.id.rb2)
        val rb3: RadioButton = itemView.findViewById(R.id.rb3)
        val rb4: RadioButton = itemView.findViewById(R.id.rb4)
    }
}
