package com.example.fyp.activity

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.fyp.R
import com.example.fyp.api.ApiClient
import com.example.fyp.model.AddDCRequest
import com.example.fyp.model.AddDCResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AddDCMemberActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_dc_member)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnCreate = findViewById<Button>(R.id.btnCreate)
        val btnCancel = findViewById<TextView>(R.id.btnCancel)

        val etName = findViewById<EditText>(R.id.etName)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        btnBack.setOnClickListener { finish() }
        btnCancel.setOnClickListener { finish() }

        btnCreate.setOnClickListener {

            val name = etName.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (name.isEmpty() || username.isEmpty() ||
                email.isEmpty() || password.isEmpty()
            ) {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            btnCreate.isEnabled = false

            val requestBody = AddDCRequest(
                name = name,
                username = username,
                email = email,
                password = password
            )

            ApiClient.apiService.addCommitteeMember(requestBody)
                .enqueue(object : Callback<AddDCResponse> {

                    override fun onResponse(
                        call: Call<AddDCResponse>,
                        response: Response<AddDCResponse>
                    ) {

                        btnCreate.isEnabled = true

                        try {

                            val result = response.body()

                            if (response.isSuccessful) {

                                // ❌ ERROR FROM FLASK ({"error": "..."} )
                                if (!result?.error.isNullOrEmpty()) {

                                    Toast.makeText(
                                        this@AddDCMemberActivity,
                                        result?.error,
                                        Toast.LENGTH_LONG
                                    ).show()

                                } else {

                                    // ✅ SUCCESS
                                    Toast.makeText(
                                        this@AddDCMemberActivity,
                                        result?.message ?: "Committee Member Added Successfully",
                                        Toast.LENGTH_LONG
                                    ).show()

                                    // clear fields
                                    etName.text.clear()
                                    etUsername.text.clear()
                                    etEmail.text.clear()
                                    etPassword.text.clear()

                                    finish()
                                }

                            } else {

                                // backend error body (safe read)
                                val errorBody = response.errorBody()?.string()

                                Toast.makeText(
                                    this@AddDCMemberActivity,
                                    errorBody ?: "Server Error: ${response.code()}",
                                    Toast.LENGTH_LONG
                                ).show()
                            }

                        } catch (e: Exception) {

                            Toast.makeText(
                                this@AddDCMemberActivity,
                                "Parsing Error: ${e.localizedMessage}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }

                    override fun onFailure(call: Call<AddDCResponse>, t: Throwable) {

                        btnCreate.isEnabled = true

                        Toast.makeText(
                            this@AddDCMemberActivity,
                            "Connection Failed: ${t.localizedMessage}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }
    }
}