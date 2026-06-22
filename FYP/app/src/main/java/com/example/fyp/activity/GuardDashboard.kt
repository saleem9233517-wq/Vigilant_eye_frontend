package com.example.fyp.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyp.R
import com.example.fyp.adapter.ExitControlAdapter
import com.example.fyp.api.ApiClient
import com.example.fyp.model.ExitControlModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class GuardDashboardActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var exitAdapter: ExitControlAdapter
    private lateinit var tvGuardName: TextView

    private val list = ArrayList<ExitControlModel>()
    private var username: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guard_dashboard)

        tvGuardName = findViewById(R.id.tvGuardHeader)
        recyclerView = findViewById(R.id.rvExitControl)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        exitAdapter = ExitControlAdapter(list)
        recyclerView.adapter = exitAdapter

        // Get username
        username = intent.getStringExtra("username") ?: ""

        if (username.isEmpty()) {
            username = getSharedPreferences("USER", MODE_PRIVATE)
                .getString("username", "") ?: ""
        }

        tvGuardName.text = "Welcome $username 👋"

        if (username.isNotEmpty()) {
            getSharedPreferences("USER", MODE_PRIVATE)
                .edit()
                .putString("username", username)
                .apply()
        }

        fetchGuardDetections()
    }

    private fun fetchGuardDetections() {

        ApiClient.apiService.detections_pending_not_allowed()
            .enqueue(object : Callback<List<ExitControlModel>> {

                override fun onResponse(
                    call: Call<List<ExitControlModel>>,
                    response: Response<List<ExitControlModel>>
                ) {

                    if (response.isSuccessful) {

                        list.clear()

                        response.body()?.let {
                            list.addAll(it)
                        }

                        exitAdapter.notifyDataSetChanged()

                    } else {
                        Toast.makeText(
                            this@GuardDashboardActivity,
                            "Server Error: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()

                        Log.e("GUARD_API", response.errorBody()?.string().toString())
                    }
                }

                override fun onFailure(call: Call<List<ExitControlModel>>, t: Throwable) {

                    Toast.makeText(
                        this@GuardDashboardActivity,
                        "API Error: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()

                    Log.e("GUARD_API", "Failure", t)
                }
            })
    }

    override fun onBackPressed() {
        super.onBackPressed()
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
//
//package com.example.fyp.activity
//
//import android.content.Intent
//import android.os.Bundle
//import android.util.Log
//import android.view.View
//import android.widget.ProgressBar
//import android.widget.TextView
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.recyclerview.widget.LinearLayoutManager
//import androidx.recyclerview.widget.RecyclerView
//import com.example.fyp.R
//import com.example.fyp.adapter.ExitControlAdapter
//import com.example.fyp.api.ApiClient
//import com.example.fyp.model.CombinedModel
//import retrofit2.Call
//import retrofit2.Callback
//import retrofit2.Response
//
//class GuardDashboardActivity : AppCompatActivity() {
//
//    private lateinit var recyclerView: RecyclerView
//    private lateinit var exitAdapter: ExitControlAdapter
//    private lateinit var progressBar: ProgressBar
//    private lateinit var tvGuardName: TextView
//
//    private val list = ArrayList<CombinedModel>()
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_guard_dashboard)
//
//        tvGuardName = findViewById(R.id.tvGuardHeader)
//        recyclerView = findViewById(R.id.rvExitControl)
//        progressBar = findViewById(R.id.progressBar)
//
//        recyclerView.layoutManager = LinearLayoutManager(this)
//
//        exitAdapter = ExitControlAdapter(list)
//        recyclerView.adapter = exitAdapter
//
//        fetchData()
//    }
//
//    private fun fetchData() {
//
//        progressBar.visibility = View.VISIBLE
//
//        ApiClient.apiService.getPendingOrNotAllowed()
//            .enqueue(object : Callback<List<CombinedModel>> {
//
//                override fun onResponse(
//                    call: Call<List<CombinedModel>>,
//                    response: Response<List<CombinedModel>>
//                ) {
//
//                    progressBar.visibility = View.GONE
//
//                    if (response.isSuccessful) {
//
//                        list.clear()
//                        response.body()?.let {
//                            list.addAll(it)
//                        }
//
//                        exitAdapter.notifyDataSetChanged()
//
//                    } else {
//
//                        Toast.makeText(
//                            this@GuardDashboardActivity,
//                            "Server Error: ${response.code()}",
//                            Toast.LENGTH_SHORT
//                        ).show()
//
//                        Log.e("API_ERROR", response.errorBody()?.string().toString())
//                    }
//                }
//
//                override fun onFailure(call: Call<List<CombinedModel>>, t: Throwable) {
//
//                    progressBar.visibility = View.GONE
//
//                    Toast.makeText(
//                        this@GuardDashboardActivity,
//                        t.message ?: "Network Error",
//                        Toast.LENGTH_SHORT
//                    ).show()
//
//                    Log.e("API_ERROR", "Failure", t)
//                }
//            })
//    }
//
//    override fun onBackPressed() {
//        super.onBackPressed()
//        startActivity(Intent(this, LoginActivity::class.java))
//        finish()
//    }
//}