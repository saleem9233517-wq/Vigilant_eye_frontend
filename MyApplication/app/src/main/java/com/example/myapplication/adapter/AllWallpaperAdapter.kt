package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.WallpaperModel

class AllWallpaperAdapter(
    private val list: List<WallpaperModel>,
    private val onClick: (WallpaperModel) -> Unit
) : RecyclerView.Adapter<AllWallpaperAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        private val imgWallpaper: ImageView =
            itemView.findViewById(R.id.imgWallpaper)

        fun bind(item: WallpaperModel) {

            if (item.imageUri != null) {
                imgWallpaper.setImageURI(item.imageUri)
            } else if (item.imageRes != null) {
                imgWallpaper.setImageResource(item.imageRes)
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
                R.layout.item_wallpaper_grid,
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

    override fun getItemCount(): Int = list.size
}