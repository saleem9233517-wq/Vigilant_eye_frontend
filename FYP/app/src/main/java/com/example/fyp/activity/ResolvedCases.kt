//package com.example.fyp.activity
//
//import android.os.Bundle
//import android.util.Log
//import android.view.View
//import android.widget.ProgressBar
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.recyclerview.widget.LinearLayoutManager
//import androidx.recyclerview.widget.RecyclerView
//import com.example.fyp.adapter.ResolvedAdapter
//import com.example.fyp.api.ApiClient
//import com.example.fyp.model.PenaltyModel
//import retrofit2.Call
//import retrofit2.Callback
//import retrofit2.Response
//
//class ResolvedCases : AppCompatActivity(),
//    ResolvedAdapter.OnResolveClickListener {
//
//    private lateinit var rvPending: RecyclerView
//    private lateinit var progressBar: ProgressBar
//
//    private lateinit var pendingAdapter: ResolvedAdapter
//    private val pendingList = ArrayList<PenaltyModel>()
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(com.example.fyp.R.layout.activity_resolved_cases)
//
//        rvPending = findViewById(com.example.fyp.R.id.rvPending)
//        progressBar = findViewById(com.example.fyp.R.id.progressBar)
//
//        rvPending.layoutManager = LinearLayoutManager(this)
//
//        pendingAdapter = ResolvedAdapter(pendingList, this)
//        rvPending.adapter = pendingAdapter
//
//        loadAllPenalties()
//    }
//
//    // ================= ONLY PENDING LOAD =================
//    private fun loadAllPenalties() {
//
//        progressBar.visibility = View.VISIBLE
//
//        ApiClient.apiService.getAllPenalties()
//            .enqueue(object : Callback<List<PenaltyModel>> {
//
//                override fun onResponse(
//                    call: Call<List<PenaltyModel>>,
//                    response: Response<List<PenaltyModel>>
//                ) {
//
//                    progressBar.visibility = View.GONE
//
//                    if (response.isSuccessful) {
//
//                        pendingList.clear()
//
//                        val data = response.body()
//
//                        if (data.isNullOrEmpty()) {
//                            Toast.makeText(
//                                this@ResolvedCases,
//                                "No Data Found",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                            return
//                        }
//
//                        data.forEach { item ->
//
//                            Log.d("STATUS_CHECK", "STATUS = ${item.status}")
//
//                            val status = item.status?.trim()?.lowercase()
//
//                            // SAFE FILTER (handles Pending / pending / null)
//                            if (status == null || status == "pending") {
//                                pendingList.add(item)
//                            }
//                        }
//
//                        pendingAdapter.notifyDataSetChanged()
//
//                    } else {
//                        Toast.makeText(
//                            this@ResolvedCases,
//                            "Server Error: ${response.code()}",
//                            Toast.LENGTH_SHORT
//                        ).show()
//                    }
//                }
//
//                override fun onFailure(call: Call<List<PenaltyModel>>, t: Throwable) {
//                    progressBar.visibility = View.GONE
//                    Toast.makeText(this@ResolvedCases, t.message, Toast.LENGTH_SHORT).show()
//                }
//            })
//    }
//
//    // ================= RESOLVE CLICK =================
//    override fun onResolveClick(position: Int, item: PenaltyModel) {
//
//        progressBar.visibility = View.VISIBLE
//
//        val body = hashMapOf<String, Any>(
//            "penalty_id" to item.penalty_id
//        )
//
//        ApiClient.apiService.resolvePenalty(body)
//            .enqueue(object : Callback<Map<String, Any>> {
//
//                override fun onResponse(
//                    call: Call<Map<String, Any>>,
//                    response: Response<Map<String, Any>>
//                ) {
//
//                    progressBar.visibility = View.GONE
//
//                    if (response.isSuccessful) {
//
//                        Toast.makeText(
//                            this@ResolvedCases,
//                            "Resolved Successfully",
//                            Toast.LENGTH_SHORT
//                        ).show()
//
//                        if (position in pendingList.indices) {
//                            pendingList.removeAt(position)
//                            pendingAdapter.notifyItemRemoved(position)
//                        }
//
//                    } else {
//                        Toast.makeText(
//                            this@ResolvedCases,
//                            "Failed",
//                            Toast.LENGTH_SHORT
//                        ).show()
//                    }
//                }
//
//                override fun onFailure(call: Call<Map<String, Any>>, t: Throwable) {
//                    progressBar.visibility = View.GONE
//                    Toast.makeText(this@ResolvedCases, t.message, Toast.LENGTH_SHORT).show()
//                }
//            })
//    }
//}


package com.example.fyp.activity

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyp.R
import com.example.fyp.adapter.ResolvedAdapter
import com.example.fyp.api.ApiClient
import com.example.fyp.model.PenaltyModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ResolvedCases : AppCompatActivity(),
    ResolvedAdapter.OnResolveClickListener {

    private lateinit var rvPending: RecyclerView
    private lateinit var progressBar: ProgressBar

    private lateinit var pendingAdapter: ResolvedAdapter
    private val pendingList = ArrayList<PenaltyModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resolved_cases)

        rvPending = findViewById(R.id.rvPending)
        progressBar = findViewById(R.id.progressBar)

        rvPending.layoutManager = LinearLayoutManager(this)

        pendingAdapter = ResolvedAdapter(pendingList, this)
        rvPending.adapter = pendingAdapter

        loadAllPenalties()
    }

    // ================= LOAD PENALTIES =================
    private fun loadAllPenalties() {

        progressBar.visibility = View.VISIBLE

        ApiClient.apiService.getAllPenalties()
            .enqueue(object : Callback<List<PenaltyModel>> {

                override fun onResponse(
                    call: Call<List<PenaltyModel>>,
                    response: Response<List<PenaltyModel>>
                ) {

                    progressBar.visibility = View.GONE

                    if (response.isSuccessful) {

                        pendingList.clear()

                        response.body()?.forEach { item ->
                            val status = item.status?.trim()?.lowercase()

                            if (status == null || status == "pending") {
                                pendingList.add(item)
                            }
                        }

                        pendingAdapter.notifyDataSetChanged()

                    } else {
                        Toast.makeText(
                            this@ResolvedCases,
                            "Server Error: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<List<PenaltyModel>>, t: Throwable) {
                    progressBar.visibility = View.GONE
                    Toast.makeText(this@ResolvedCases, t.message, Toast.LENGTH_SHORT).show()
                }
            })
    }

    // ================= RESOLVE CLICK (FIXED) =================
    override fun onResolveClick(position: Int, item: PenaltyModel) {

        progressBar.visibility = View.VISIBLE

        val body = hashMapOf<String, Any>(
            "penalty_id" to item.penalty_id
        )

        ApiClient.apiService.resolvePenalty(body)
            .enqueue(object : Callback<Map<String, Any>> {

                override fun onResponse(
                    call: Call<Map<String, Any>>,
                    response: Response<Map<String, Any>>
                ) {

                    progressBar.visibility = View.GONE

                    if (response.isSuccessful) {

                        Toast.makeText(
                            this@ResolvedCases,
                            "Resolved Successfully",
                            Toast.LENGTH_SHORT
                        ).show()

                        // ✅ SAFE REMOVE (NO CRASH EVER)
                        pendingList.remove(item)
                        pendingAdapter.notifyDataSetChanged()

                    } else {
                        Toast.makeText(
                            this@ResolvedCases,
                            "Failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<Map<String, Any>>, t: Throwable) {
                    progressBar.visibility = View.GONE
                    Toast.makeText(this@ResolvedCases, t.message, Toast.LENGTH_SHORT).show()
                }
            })
    }
}