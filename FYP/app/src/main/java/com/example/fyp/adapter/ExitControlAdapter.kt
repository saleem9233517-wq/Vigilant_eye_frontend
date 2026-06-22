package com.example.fyp.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fyp.databinding.ItemExitControlBinding
import com.example.fyp.model.ExitControlModel

class ExitControlAdapter(
    private val exitList: List<ExitControlModel>
) : RecyclerView.Adapter<ExitControlAdapter.ExitViewHolder>() {

    inner class ExitViewHolder(val binding: ItemExitControlBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExitViewHolder {
        val binding = ItemExitControlBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ExitViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExitViewHolder, position: Int) {
        val item = exitList[position]

        holder.binding.tvStudentName.text = item.student_name ?: "-"
        holder.binding.tvRegNo.text = item.registration_number ?: "-"
        holder.binding.tvSection.text = "Section: ${item.section ?: "-"}"
        holder.binding.tvActivity.text = item.detected_activity ?: "-"

        val status = item.penalty_status?.trim()?.lowercase()

        holder.binding.tvECLStatus.text = item.penalty_status ?: "-"

        if (status == "pending") {
            holder.binding.tvECLStatus.setBackgroundColor(Color.parseColor("#FFF3CD"))
            holder.binding.tvECLStatus.setTextColor(Color.parseColor("#856404"))
        } else if (status == "approved") {
            holder.binding.tvECLStatus.setBackgroundColor(Color.parseColor("#D4EDDA"))
            holder.binding.tvECLStatus.setTextColor(Color.parseColor("#155724"))
        } else {
            holder.binding.tvECLStatus.setBackgroundColor(Color.TRANSPARENT)
            holder.binding.tvECLStatus.setTextColor(Color.BLACK)
        }
    }

    override fun getItemCount(): Int = exitList.size
}