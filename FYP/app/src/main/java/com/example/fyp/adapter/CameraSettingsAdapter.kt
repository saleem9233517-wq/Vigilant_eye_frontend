package com.example.fyp.adapter

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.fyp.R
import com.example.fyp.api.ApiClient
import com.example.fyp.databinding.ItemCameraBinding
import com.example.fyp.model.CameraSettingModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CameraSettingsAdapter(
    private var list: ArrayList<CameraSettingModel>
) : RecyclerView.Adapter<CameraSettingsAdapter.ViewHolder>() {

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

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {

        val item = list.getOrNull(position) ?: return
        val context = holder.itemView.context

        holder.binding.tvLocation.text = item.location ?: "No Location"
        holder.binding.tvStatus.text =
            if (item.isActive == true) "Active" else "Inactive"

        val imageUrl = item.ipAddress ?: ""
        if (imageUrl.isNotEmpty()) {
            Glide.with(context)
                .load(imageUrl)
                .placeholder(R.drawable.ic_camera_placeholder)
                .error(R.drawable.ic_camera_error)
                .into(holder.binding.imgCamera)
        } else {
            holder.binding.imgCamera.setImageResource(R.drawable.ic_camera_placeholder)
        }

        // =========================
        // ✅ EDIT BUTTON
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
            // LOAD LOCATIONS FROM API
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

                        // preselect current value
                        val index = locations.indexOf(item.location)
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

            // =========================
            // SAVE BUTTON
            // =========================
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {

                val selectedLocation = spLocation.selectedItem?.toString() ?: ""
                val cameraIp = etIp.text.toString()

                item.location = selectedLocation
                item.ipAddress = cameraIp

                notifyItemChanged(position)

                Toast.makeText(
                    context,
                    "Updated: $selectedLocation",
                    Toast.LENGTH_SHORT
                ).show()

                dialog.dismiss()
            }
        }
    }

    fun updateData(newList: ArrayList<CameraSettingModel>?) {
        list = newList ?: arrayListOf()
        notifyDataSetChanged()
    }
}