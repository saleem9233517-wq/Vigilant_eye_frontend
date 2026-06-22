package com.example.fyp.adapter

import android.app.AlertDialog
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.fyp.R
import com.example.fyp.activity.LiveFeedActivity
import com.example.fyp.api.ApiClient
import com.example.fyp.databinding.ItemCameraBinding
import com.example.fyp.model.CameraModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.SimpleDateFormat
import java.util.*

class DCCameraAdapter(
    private var list: List<CameraModel> = listOf()
) : RecyclerView.Adapter<DCCameraAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemCameraBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCameraBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]
        val context = holder.itemView.context

        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        val currentTime = sdf.format(Date())

        // =========================
        // CAMERA DATA
        // =========================
        holder.binding.tvLocation.text = item.camera_name ?: "Unknown"
        holder.binding.tvStatus.text = item.status ?: "NORMAL"
        holder.binding.tvTime.text = item.time ?: currentTime

        Glide.with(context)
            .load(item.rtsp_url)
            .placeholder(R.drawable.ic_camera_placeholder)
            .error(R.drawable.ic_camera_error)
            .into(holder.binding.imgCamera)

        // =========================
        // LIVE FEED CLICK
        // =========================
        holder.itemView.setOnClickListener {

            val intent = Intent(context, LiveFeedActivity::class.java)

            intent.putExtra("camera_name", item.camera_name ?: "Camera")
            intent.putExtra("camera_location", item.location ?: "Unknown")
            intent.putExtra("camera_image", item.rtsp_url)
            intent.putExtra("camera_status", item.status ?: "UNKNOWN")
            intent.putExtra("camera_time", item.time ?: currentTime)

            context.startActivity(intent)
        }

        // =========================
        // ✅ EDIT BUTTON (NEW)
        // =========================
        holder.binding.btnEdit.setOnClickListener {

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
            // SAVE BUTTON SAFE HANDLING
            // =========================
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {

                val selectedLocation = spLocation.selectedItem?.toString() ?: ""
                val cameraIp = etIp.text.toString()

                Toast.makeText(
                    context,
                    "Updated: $selectedLocation | $cameraIp",
                    Toast.LENGTH_SHORT
                ).show()

                dialog.dismiss()
            }

            // =========================
            // LOAD LOCATIONS (API READY)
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

    override fun getItemCount(): Int = list.size

    fun updateData(newList: List<CameraModel>?) {
        list = newList ?: listOf()
        notifyDataSetChanged()
    }
}