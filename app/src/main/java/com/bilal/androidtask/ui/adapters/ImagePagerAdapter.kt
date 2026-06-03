package com.bilal.androidtask.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bilal.androidtask.R
import com.bumptech.glide.Glide

class ImagePagerAdapter(private var images: List<String>) :
    RecyclerView.Adapter<ImagePagerAdapter.ViewHolder>() {

    fun updateImages(newImages: List<String>) {
        images = newImages
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image_pager, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Glide.with(holder.itemView.context)
            .load(images[position])
            .into(holder.imageView)
    }

    override fun getItemCount() = images.size

    class ViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view) {
        val imageView: android.widget.ImageView = view.findViewById(R.id.ivProductImage)
    }
}