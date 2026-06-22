package com.example.fyp.adapter

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.fyp.R
import com.example.fyp.model.DetectionItem
import com.example.fyp.model.Student

class DetectionAdapter(
    private var list: ArrayList<DetectionItem>,
    var selectionMode: Boolean,
    private val onStudentSelect: (DetectionItem, Student, Boolean) -> Unit
) : RecyclerView.Adapter<DetectionAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val txtActivity: TextView = itemView.findViewById(R.id.txtActivity)
        val txtLocation: TextView = itemView.findViewById(R.id.txtLocation)
        val txtSection: TextView = itemView.findViewById(R.id.txtSection)
        val studentContainer: LinearLayout = itemView.findViewById(R.id.studentContainer)
        val videoView: VideoView = itemView.findViewById(R.id.videoView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_detection, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]

        holder.txtActivity.text = "Activity: ${item.detectedActivity ?: "-"}"
        holder.txtLocation.text = "Location: ${item.location ?: "-"}"

        val firstStudent = item.students?.firstOrNull()

        holder.txtSection.text =
            "Section: ${firstStudent?.section ?: "-"} | Semester: ${firstStudent?.semester ?: "-"}\nAccuracy: ${item.accuracy ?: 0.0}%"

        // ================= VIDEO (FIXED STABLE VERSION) =================

        val videoUrl = item.videoPath

        holder.videoView.stopPlayback()

        if (videoUrl.isNullOrEmpty()) {
            holder.videoView.visibility = View.GONE
        } else {

            holder.videoView.visibility = View.VISIBLE

            val uri = Uri.parse(videoUrl)

            // IMPORTANT: set video once
            holder.videoView.setVideoURI(uri)

            holder.videoView.setOnPreparedListener { mp ->
                mp.isLooping = true
            }

            holder.videoView.setOnErrorListener { _, _, _ ->
                Toast.makeText(
                    holder.itemView.context,
                    "Video cannot play",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            holder.videoView.setOnClickListener {

                try {
                    if (holder.videoView.isPlaying) {
                        holder.videoView.pause()
                    } else {
                        holder.videoView.start()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }

        // ================= STUDENTS (UNCHANGED) =================

        holder.studentContainer.removeAllViews()

        item.students?.forEach { student ->

            val row = LinearLayout(holder.itemView.context).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            val checkBox = CheckBox(holder.itemView.context).apply {
                visibility = if (selectionMode) View.VISIBLE else View.GONE
            }

            val textView = TextView(holder.itemView.context).apply {
                text = "${student.studentName} (${student.registrationNumber})"
                textSize = 15f
            }

            row.addView(checkBox)
            row.addView(textView)
            holder.studentContainer.addView(row)

            checkBox.setOnCheckedChangeListener { _, isChecked ->
                onStudentSelect(item, student, isChecked)
            }
        }
    }

    override fun getItemCount(): Int = list.size
}