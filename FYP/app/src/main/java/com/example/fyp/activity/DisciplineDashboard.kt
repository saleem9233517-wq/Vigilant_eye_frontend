package com.example.fyp.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.fyp.adapter.DCCameraAdapter
import com.example.fyp.api.ApiClient
import com.example.fyp.databinding.ActivityDisciplineDashboardBinding
import com.example.fyp.model.AllCameraResponse
import com.example.fyp.model.CameraStatsResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DisciplineDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDisciplineDashboardBinding
    private lateinit var adapter: DCCameraAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDisciplineDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // RecyclerView setup
        adapter = DCCameraAdapter()
        binding.recyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerView.adapter = adapter

        // Username
        val username = intent.getStringExtra("username") ?: "Unknown User"
        binding.tvUserName.text = username

        // Loading state
        binding.tvTotal.text = "..."
        binding.tvActive.text = "..."
        binding.tvInactive.text = "..."

        // STEP 1: load stats first
        fetchCameraStats()

        // Buttons
        binding.btnAlert.setOnClickListener {
            startActivity(Intent(this, AlertActivity::class.java))
        }

        binding.btnHandleFines.setOnClickListener {
            val intent = Intent(this, HandleFineActivity::class.java)
            intent.putExtra("incident_id", 1)
            startActivity(intent)
        }

        binding.btnUploadVideo.setOnClickListener {
            startActivity(Intent(this, VideoAnalysisActivity::class.java))
        }
    }

    // =========================
    // API 1: CAMERA STATS
    // =========================
    private fun fetchCameraStats() {

        ApiClient.apiService.getCameraStats()
            .enqueue(object : Callback<CameraStatsResponse> {

                override fun onResponse(
                    call: Call<CameraStatsResponse>,
                    response: Response<CameraStatsResponse>
                ) {

                    if (response.isSuccessful && response.body() != null) {

                        val data = response.body()!!

                        val active = data.active ?: 0
                        val inactive = data.inactive ?: 0
                        val total = data.total ?: (active + inactive)

                        binding.tvActive.text = active.toString()
                        binding.tvInactive.text = inactive.toString()
                        binding.tvTotal.text = total.toString()

                        // AFTER STATS → LOAD CAMERAS
                        fetchCameras()

                    } else {
                        Toast.makeText(
                            this@DisciplineDashboardActivity,
                            "Failed to load stats",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(call: Call<CameraStatsResponse>, t: Throwable) {
                    Toast.makeText(
                        this@DisciplineDashboardActivity,
                        "Stats Error: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }

    // =========================
    // API 2: ALL CAMERAS
    // =========================
    private fun fetchCameras() {

        ApiClient.apiService.getCameras()
            .enqueue(object : Callback<AllCameraResponse> {

                override fun onResponse(
                    call: Call<AllCameraResponse>,
                    response: Response<AllCameraResponse>
                ) {

                    if (response.isSuccessful && response.body() != null) {

                        val data = response.body()!!

                        // show camera list
                        adapter.updateData(data.cameras)

                    } else {
                        Toast.makeText(
                            this@DisciplineDashboardActivity,
                            "Camera list empty",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(call: Call<AllCameraResponse>, t: Throwable) {
                    Toast.makeText(
                        this@DisciplineDashboardActivity,
                        "Camera API Error: ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
    override fun onBackPressed() {
        super.onBackPressed()
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}