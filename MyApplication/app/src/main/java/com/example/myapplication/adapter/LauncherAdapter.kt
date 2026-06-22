package com.example.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.LauncherModel

class LauncherAdapter(
    private val list:ArrayList<LauncherModel>
):RecyclerView.Adapter<LauncherAdapter.ViewHolder>() {

    class ViewHolder(itemView:View):RecyclerView.ViewHolder(itemView){

        val icon=itemView.findViewById<ImageView>(R.id.imgLauncher)
        val name=itemView.findViewById<TextView>(R.id.txtName)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view=LayoutInflater.from(parent.context)
            .inflate(R.layout.item_launcher,parent,false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model=list[position]

        holder.icon.setImageResource(model.icon)
        holder.name.text=model.name
    }
}