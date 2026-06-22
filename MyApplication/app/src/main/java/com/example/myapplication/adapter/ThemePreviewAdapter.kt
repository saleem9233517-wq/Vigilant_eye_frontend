package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.ThemeModel

class ThemePreviewAdapter(
    private val list: List<ThemeModel>,
    private val onClick: (ThemeModel) -> Unit
) : RecyclerView.Adapter<ThemePreviewAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val imgTheme: ImageView =
            itemView.findViewById(R.id.imgTheme)

        private val txtThemeName: TextView =
            itemView.findViewById(R.id.txtThemeName)

        fun bind(item: ThemeModel) {

            imgTheme.setImageResource(item.image)
            txtThemeName.text = item.name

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
                R.layout.item_theme_preview,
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