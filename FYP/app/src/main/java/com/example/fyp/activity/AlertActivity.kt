package com.example.fyp.activity

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyp.R
import com.example.fyp.adapter.DetectionAdapter
import com.example.fyp.api.ApiClient
import com.example.fyp.model.DetectionItem
import com.example.fyp.model.PenaltyRequest
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AlertActivity : AppCompatActivity() {

    private lateinit var recyclerDetections: RecyclerView
    private lateinit var adapter: DetectionAdapter
    private lateinit var etPenaltyMessage: EditText
    private lateinit var btnSubmitPenalty: Button

    private var detectionList = ArrayList<DetectionItem>()
    private var selectionMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alert)

        recyclerDetections = findViewById(R.id.recyclerDetections)
        etPenaltyMessage = findViewById(R.id.etPenaltyMessage)
        btnSubmitPenalty = findViewById(R.id.btnSubmitPenalty)

        recyclerDetections.layoutManager = LinearLayoutManager(this)

        adapter = DetectionAdapter(
            detectionList,
            selectionMode
        ) { detectionItem, studentItem, isChecked ->
            detectionItem.isSelected = isChecked
        }

        recyclerDetections.adapter = adapter

        loadDetections()

        findViewById<View>(R.id.btnSelect).setOnClickListener {
            selectionMode = true
            adapter.selectionMode = true
            adapter.notifyDataSetChanged()
        }

        findViewById<View>(R.id.btnAddFine).setOnClickListener {

            val selected = detectionList.filter { it.isSelected }

            if (selected.isEmpty()) {
                Toast.makeText(this, "Select detection first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            etPenaltyMessage.visibility = View.VISIBLE
            btnSubmitPenalty.visibility = View.VISIBLE
        }

        btnSubmitPenalty.setOnClickListener {

            val message = etPenaltyMessage.text.toString().trim()

            if (message.isEmpty()) {
                Toast.makeText(this, "Enter penalty message", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedItems = detectionList.filter { it.isSelected }

            if (selectedItems.isEmpty()) {
                Toast.makeText(this, "No detection selected", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            for (item in selectedItems) {

                val detectionId = item.detectionId ?: continue
                val students = item.students ?: emptyList()

                for (student in students) {

                    val regno = student.registrationNumber?.trim()
                    if (regno.isNullOrEmpty()) continue

                    val request = PenaltyRequest(
                        detection_id = detectionId,
                        penalty_message = message,
                        regno = regno
                    )

                    ApiClient.apiService.addPenalty(request)
                        .enqueue(object : Callback<Void> {

                            override fun onResponse(
                                call: Call<Void>,
                                response: Response<Void>
                            ) {

                                if (response.isSuccessful) {

                                    runOnUiThread {

                                        Toast.makeText(
                                            this@AlertActivity,
                                            "Penalty Added for $regno",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                    // ✅ FIXED SAFE REMOVE (NO CRASH)
                                    val index = detectionList.indexOfFirst {
                                        it.detectionId == item.detectionId
                                    }

                                    if (index != -1) {

                                        val updatedStudents =
                                            detectionList[index].students?.filter {
                                                it.registrationNumber != regno
                                            }

                                        detectionList[index].students = updatedStudents

                                        // ✅ remove full card if empty
                                        if (updatedStudents.isNullOrEmpty()) {
                                            detectionList.removeAt(index)
                                        }

                                        runOnUiThread {
                                            adapter.notifyDataSetChanged()
                                        }
                                    }
                                }
                            }

                            override fun onFailure(call: Call<Void>, t: Throwable) {
                                Log.e("PENALTY_FAILURE", t.message.toString())
                            }
                        })
                }
            }

            etPenaltyMessage.text.clear()
            etPenaltyMessage.visibility = View.GONE
            btnSubmitPenalty.visibility = View.GONE

            detectionList.forEach { it.isSelected = false }
            adapter.notifyDataSetChanged()

            Toast.makeText(this, "Penalty Applied Successfully", Toast.LENGTH_LONG).show()
        }
    }

    private fun loadDetections() {

        ApiClient.apiService.getDetectionsWithoutPenalty()
            .enqueue(object : Callback<List<DetectionItem>> {

                override fun onResponse(
                    call: Call<List<DetectionItem>>,
                    response: Response<List<DetectionItem>>
                ) {

                    if (response.isSuccessful) {

                        detectionList.clear()
                        detectionList.addAll(response.body() ?: emptyList())

                        adapter.notifyDataSetChanged()
                    }
                }

                override fun onFailure(call: Call<List<DetectionItem>>, t: Throwable) {
                    Log.e("ALERT_API", t.message.toString())
                }
            })
    }
}