package com.example.aiinterview.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aiinterview.R
import com.example.aiinterview.models.QuickAccessItem

class QuickAccessAdapter(
    private val items: List<QuickAccessItem>,
    private val onItemClick: (QuickAccessItem) -> Unit
) : RecyclerView.Adapter<QuickAccessAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val titleSmall: TextView = view.findViewById(R.id.tvSmallTitle)
        private val titleBold: TextView = view.findViewById(R.id.tvBoldTitle)
        private val subtitle: TextView = view.findViewById(R.id.tvSubtitle)
        private val image: ImageView = view.findViewById(R.id.ivThumb)

        fun bind(item: QuickAccessItem) {
            titleSmall.text = item.smallTitle
            titleBold.text = item.boldTitle
            subtitle.text = item.subtitle
            image.setImageResource(item.imageRes)

            itemView.setOnClickListener { onItemClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quick_access, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
