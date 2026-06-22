package com.example.fyp.adapter

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.fyp.R
import com.example.fyp.model.CameraModel
import com.example.fyp.api.ApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CameraAdapter(
    private val list: List<CameraModel>
) : RecyclerView.Adapter<CameraAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val imgCamera: ImageView = itemView.findViewById(R.id.imgCamera)
        val status: TextView = itemView.findViewById(R.id.tvStatus)
        val time: TextView = itemView.findViewById(R.id.tvTime)
        val location: TextView = itemView.findViewById(R.id.tvLocation)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_camera, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]

        holder.location.text = item.name ?: "Unknown Camera"
        holder.status.text = item.status ?: "Inactive"
        holder.time.text = "10:31 PM"

        if (item.status.equals("Active", ignoreCase = true)) {
            holder.status.setTextColor(holder.itemView.context.getColor(R.color.green))
        } else {
            holder.status.setTextColor(holder.itemView.context.getColor(R.color.red))
        }

        // =========================
        // ✅ EDIT BUTTON (FIXED FINAL)
        // =========================
        holder.btnEdit.setOnClickListener {

            val context = holder.itemView.context

            val dialogView = LayoutInflater.from(context)
                .inflate(R.layout.dialog_edit_camera, null)

            val spLocation = dialogView.findViewById<Spinner>(R.id.spLocation)
            val etIp = dialogView.findViewById<EditText>(R.id.etCameraIp)

            val dialog = AlertDialog.Builder(context)
                .setTitle("Edit Camera")
                .setView(dialogView)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null)
                .create()

            dialog.show()

            // =========================
            // 🔥 SAFE SAVE BUTTON
            // =========================
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {

                val selectedLocation = spLocation.selectedItem?.toString() ?: ""
                val cameraIp = etIp.text.toString()

                item.name = selectedLocation
                notifyItemChanged(holder.adapterPosition)

                Toast.makeText(
                    context,
                    "Updated: $selectedLocation | $cameraIp",
                    Toast.LENGTH_SHORT
                ).show()

                dialog.dismiss()
            }

            // =========================
            // 🔥 LOAD LOCATIONS FROM API
            // =========================
            ApiClient.apiService.getLocations()
                .enqueue(object : Callback<List<String>> {

                    override fun onResponse(
                        call: Call<List<String>>,
                        response: Response<List<String>>
                    ) {
                        val locations = response.body() ?: emptyList()

                        val adapter = ArrayAdapter(
                            context,
                            android.R.layout.simple_spinner_dropdown_item,
                            locations
                        )

                        spLocation.adapter = adapter

                        val index = locations.indexOf(item.name)
                        if (index >= 0) {
                            spLocation.setSelection(index)
                        }
                    }

                    override fun onFailure(call: Call<List<String>>, t: Throwable) {
                        Toast.makeText(
                            context,
                            "Failed to load locations",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
    }
}