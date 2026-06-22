package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.WallpaperModel

class WallpaperPreviewAdapter(
    private val list: List<WallpaperModel>,
    private val onClick: (WallpaperModel) -> Unit
) : RecyclerView.Adapter<WallpaperPreviewAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        private val imgWallpaper: ImageView =
            itemView.findViewById(R.id.imgWallpaper)

        fun bind(item: WallpaperModel) {

            when {

                item.imageUri != null -> {
                    imgWallpaper.setImageURI(item.imageUri)
                }

                item.imageRes != null -> {
                    imgWallpaper.setImageResource(item.imageRes)
                }

                else -> {
                    imgWallpaper.setImageResource(R.drawable.wallpaper)
                }
            }

            itemView.setOnClickListener {
                onClick(item)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_wallpaper_preview,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }
}