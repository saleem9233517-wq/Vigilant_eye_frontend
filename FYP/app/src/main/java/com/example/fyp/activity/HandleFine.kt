package com.example.fyp.activity

import PendingPenaltyItem
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fyp.adapter.PersonAdapter
import com.example.fyp.api.ApiClient
import com.example.fyp.databinding.ActivityHandleFineBinding
import com.example.fyp.model.PendingPenaltyResponse
import com.example.fyp.model.SimpleResponse
import com.example.fyp.model.UpdateFineRequest
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HandleFineActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHandleFineBinding
    private lateinit var adapter: PersonAdapter

    private val personList = mutableListOf<PendingPenaltyItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHandleFineBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        setupClicks()
        fetchPendingPenalties()
    }

    private fun setupRecycler() {
        adapter = PersonAdapter(personList)

        binding.rvPersons.layoutManager = LinearLayoutManager(this)
        binding.rvPersons.adapter = adapter
    }

    private fun setupClicks() {

        binding.btnUpdate.setOnClickListener {
            updatePenalty()
        }

        binding.btnResolve.setOnClickListener {
            startActivity(Intent(this, ResolvedCases::class.java))
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    // ================= LOAD DATA =================
    private fun fetchPendingPenalties() {

        binding.progressBar.visibility = View.VISIBLE

        ApiClient.apiService.showAllPendingPenalties()
            .enqueue(object : Callback<PendingPenaltyResponse> {

                override fun onResponse(
                    call: Call<PendingPenaltyResponse>,
                    response: Response<PendingPenaltyResponse>
                ) {

                    binding.progressBar.visibility = View.GONE

                    if (response.isSuccessful) {

                        personList.clear()
                        personList.addAll(
                            response.body()?.pending_penalties ?: emptyList()
                        )

                        adapter.notifyDataSetChanged()

                    } else {

                        Toast.makeText(
                            this@HandleFineActivity,
                            "No data found",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(
                    call: Call<PendingPenaltyResponse>,
                    t: Throwable
                ) {

                    binding.progressBar.visibility = View.GONE

                    Toast.makeText(
                        this@HandleFineActivity,
                        t.message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }

    // ================= UPDATE PENALTY =================
    private fun updatePenalty() {

        val selected = personList.filter { it.isSelected }

        if (selected.isEmpty()) {
            Toast.makeText(this, "Select records", Toast.LENGTH_SHORT).show()
            return
        }

        val message = binding.etPenaltyInput.text.toString().trim()

        if (message.isEmpty()) {
            Toast.makeText(this, "Enter message", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progressBar.visibility = View.VISIBLE

        var index = 0

        fun sendNext() {

            if (index >= selected.size) {

                binding.progressBar.visibility = View.GONE

                Toast.makeText(this, "Updated Successfully", Toast.LENGTH_SHORT).show()

                // ❌ IMPORTANT: NO REMOVE FROM LIST
                adapter.notifyDataSetChanged()

                return
            }

            val item = selected[index]

            val request = UpdateFineRequest(
                penalty_id = item.penalty_id,
                penalty_message = message,
                status = "Pending"   // ✅ keep pending
            )

            ApiClient.apiService.updatePendingPenalty(request)
                .enqueue(object : Callback<SimpleResponse> {

                    override fun onResponse(
                        call: Call<SimpleResponse>,
                        response: Response<SimpleResponse>
                    ) {

                        if (response.isSuccessful) {

                            // ✅ LIVE UPDATE ON SCREEN
                            item.penalty_message = message

                            adapter.notifyDataSetChanged()

                            index++
                            sendNext()

                        } else {

                            binding.progressBar.visibility = View.GONE

                            Toast.makeText(
                                this@HandleFineActivity,
                                "Failed",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(
                        call: Call<SimpleResponse>,
                        t: Throwable
                    ) {

                        binding.progressBar.visibility = View.GONE

                        Toast.makeText(
                            this@HandleFineActivity,
                            t.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }

        sendNext()
    }
}