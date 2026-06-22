package com.example.fyp.activity

import android.content.Context
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyp.R
import com.example.fyp.adapter.NotificationAdapter
import com.example.fyp.api.ApiClient
import com.example.fyp.model.NotificationResponse
import com.google.android.material.bottomnavigation.BottomNavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class NotificationActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NotificationAdapter
    private val list = mutableListOf<com.example.fyp.model.NotificationModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_notification)

        recyclerView = findViewById(R.id.rvNotification)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnNotification = findViewById<ImageView>(R.id.btnNotification)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = NotificationAdapter(list)
        recyclerView.adapter = adapter

        // ✅ Get username safely
        val prefs = getSharedPreferences("USER", Context.MODE_PRIVATE)
        val username = prefs.getString("username", null)

        Toast.makeText(this, "Username: $username", Toast.LENGTH_SHORT).show()

        if (!username.isNullOrEmpty()) {
            fetchNotifications(username)
        } else {
            Toast.makeText(this, "Username missing (login issue)", Toast.LENGTH_LONG).show()
        }

        btnBack.setOnClickListener { finish() }

        btnNotification.setOnClickListener {
            Toast.makeText(this, "Already here", Toast.LENGTH_SHORT).show()
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_penalty -> {
                    finish()
                    true
                }
                else -> true
            }
        }
    }

    private fun fetchNotifications(username: String) {

        val body = HashMap<String, String>()
        body["username"] = username

        ApiClient.apiService.getStudentNotifications(body)
            .enqueue(object : Callback<NotificationResponse> {

                override fun onResponse(
                    call: Call<NotificationResponse>,
                    response: Response<NotificationResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {

                        val data = response.body()!!.notifications

                        if (!data.isNullOrEmpty()) {
                            list.clear()
                            list.addAll(data)
                            adapter.notifyDataSetChanged()
                        } else {
                            Toast.makeText(
                                this@NotificationActivity,
                                "No notifications found",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    } else {
                        Toast.makeText(
                            this@NotificationActivity,
                            "Server Error: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<NotificationResponse>, t: Throwable) {
                    Toast.makeText(
                        this@NotificationActivity,
                        "API Error: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }
}