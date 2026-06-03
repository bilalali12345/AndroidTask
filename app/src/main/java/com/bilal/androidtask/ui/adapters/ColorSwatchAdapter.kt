package com.bilal.androidtask.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bilal.androidtask.R
import com.bilal.androidtask.data.model.ColorAttribute
import com.bumptech.glide.Glide

class ColorSwatchAdapter(
    private val colors: List<ColorAttribute>,
    private val onColorClick: (ColorAttribute) -> Unit
) : RecyclerView.Adapter<ColorSwatchAdapter.ViewHolder>() {

    private var selectedPosition = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_color_swatch, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val color = colors[position]
        Glide.with(holder.swatchImage.context)
            .load(color.swatch_url)
            .circleCrop()
            .into(holder.swatchImage)

        holder.selectionRing.visibility = if (position == selectedPosition) {
            android.view.View.VISIBLE
        } else {
            android.view.View.INVISIBLE
        }

        holder.itemView.setOnClickListener {
            val previous = selectedPosition
            selectedPosition = holder.adapterPosition
            notifyItemChanged(previous)
            notifyItemChanged(selectedPosition)
            onColorClick(color)
        }
    }

    override fun getItemCount() = colors.size

    class ViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view) {
        val swatchImage: com.google.android.material.imageview.ShapeableImageView =
            view.findViewById(R.id.ivColorSwatch)
        val selectionRing: android.view.View =
            view.findViewById(R.id.viewSelectionRing)
    }
}