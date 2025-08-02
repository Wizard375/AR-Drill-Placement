package com.wizprojects.arplacement

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.wizprojects.arplacement.model.Drill
import androidx.core.graphics.toColorInt

class DrillAdapter(
    private val drills: List<Drill>,
    private val onDrillClick: (Drill) -> Unit
) : RecyclerView.Adapter<DrillAdapter.DrillViewHolder>() {

    private var selectedPosition = RecyclerView.NO_POSITION

    inner class DrillViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.drillImage)
        val name: TextView = view.findViewById(R.id.drillName)

        init {
            view.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onDrillClick(drills[position])
                    val oldPos = selectedPosition
                    selectedPosition = position
                    notifyItemChanged(oldPos)
                    notifyItemChanged(position)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrillViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_drill, parent, false)
        return DrillViewHolder(view)
    }

    override fun onBindViewHolder(holder: DrillViewHolder, position: Int) {
        val drill = drills[position]
        holder.name.text = drill.name
        holder.image.setImageResource(drill.imageResId)

        // Change background if selected
        if (position == selectedPosition) {
            holder.itemView.setBackgroundResource(R.drawable.bg_card_selected) // light gray
        } else {
            holder.itemView.setBackgroundResource(R.drawable.bg_card) // original background
        }
    }

    override fun getItemCount(): Int = drills.size
}
