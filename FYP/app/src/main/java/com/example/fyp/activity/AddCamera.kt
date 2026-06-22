package com.example.fyp.activity

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatEditText
import com.example.fyp.R
import com.example.fyp.api.ApiClient
import com.google.android.material.button.MaterialButton
import com.google.android.material.switchmaterial.SwitchMaterial
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

data class AddCameraRequest(
    val camera_name: String,
    val ipAddress: String,
    val status: String,
    val direction: String
)

data class AddCameraResponse(
    val message: String? = null,
    val camera_id: Int? = null,
    val created_at: String? = null,
    val error: String? = null
)

class AddCameraActivity : AppCompatActivity() {

    private lateinit var etName: AppCompatEditText
    private lateinit var etIp: AppCompatEditText
    private lateinit var etDirection: AppCompatEditText
    private lateinit var switchStatus: SwitchMaterial
    private lateinit var btnAdd: MaterialButton
    private lateinit var btnBack: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_camera)

        etName = findViewById(R.id.etName)
        etIp = findViewById(R.id.etIp)
        etDirection = findViewById(R.id.etDirection)
        switchStatus = findViewById(R.id.switchStatus)
        btnAdd = findViewById(R.id.btnAddCamera)
        btnBack = findViewById(R.id.btnBack)

        btnBack.setOnClickListener { finish() }

        btnAdd.setOnClickListener {

            val name = etName.text?.toString()?.trim() ?: ""
            val ip = etIp.text?.toString()?.trim() ?: ""
            val direction = etDirection.text?.toString()?.trim() ?: ""
            val status = if (switchStatus.isChecked) "active" else "inactive"

            if (name.isEmpty() || ip.isEmpty() || direction.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val request = AddCameraRequest(
                camera_name = name,
                ipAddress = ip,
                status = status,
                direction = direction
            )

            addCamera(request)
        }
    }

    private fun addCamera(request: AddCameraRequest) {

        btnAdd.isEnabled = false

        ApiClient.apiService.addCamera(request)
            .enqueue(object : Callback<AddCameraResponse> {

                override fun onResponse(
                    call: Call<AddCameraResponse>,
                    response: Response<AddCameraResponse>
                ) {

                    btnAdd.isEnabled = true

                    if (response.isSuccessful) {

                        Toast.makeText(
                            this@AddCameraActivity,
                            response.body()?.message ?: "Camera Added",
                            Toast.LENGTH_LONG
                        ).show()

                        finish()

                    } else {

                        val error = response.errorBody()?.string()

                        Toast.makeText(
                            this@AddCameraActivity,
                            error ?: "Server Error",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }

                override fun onFailure(call: Call<AddCameraResponse>, t: Throwable) {

                    btnAdd.isEnabled = true

                    Toast.makeText(
                        this@AddCameraActivity,
                        "Network Error: ${t.localizedMessage}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }
}