//package com.example.fyp.activity
//
//import android.app.Activity
//import android.content.Intent
//import android.net.Uri
//import android.os.Bundle
//import android.provider.OpenableColumns
//import android.view.View
//import android.widget.*
//import androidx.appcompat.app.AppCompatActivity
//import com.example.fyp.R
//import com.example.fyp.api.ApiClient
//import com.example.fyp.model.AllCameraResponse
//import com.example.fyp.model.AnalysisResponse
//import com.example.fyp.model.CameraModel
//import okhttp3.MediaType.Companion.toMediaTypeOrNull
//import okhttp3.MultipartBody
//import okhttp3.RequestBody
//import okhttp3.RequestBody.Companion.toRequestBody
//import retrofit2.Call
//import retrofit2.Callback
//import retrofit2.Response
//
//class VideoAnalysisActivity : AppCompatActivity() {
//
//    private lateinit var btnPickVideo: Button
//    private lateinit var btnAnalyze: Button
//    private lateinit var txtSelected: TextView
//    private lateinit var txtResult: TextView
//    private lateinit var txtLocation: TextView
//    private lateinit var progressBar: ProgressBar
//    private lateinit var cameraSpinner: Spinner
//
//    private var videoUri: Uri? = null
//    private var selectedCameraId: Int = -1
//
//    private val PICK_VIDEO_REQUEST = 1001
//
//    private var cameraList: List<CameraModel> = ArrayList()
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_video_analysis)
//
//        initViews()
//        loadCameras()
//        setupListeners()
//    }
//
//    // ================= INIT =================
//
//    private fun initViews() {
//
//        btnPickVideo = findViewById(R.id.btnPickVideo)
//        btnAnalyze = findViewById(R.id.btnAnalyze)
//        txtSelected = findViewById(R.id.txtSelected)
//        txtResult = findViewById(R.id.txtResult)
//        txtLocation = findViewById(R.id.txtLocation)
//        progressBar = findViewById(R.id.progressBar)
//        cameraSpinner = findViewById(R.id.cameraSpinner)
//    }
//
//    // ================= LISTENERS =================
//
//    private fun setupListeners() {
//
//        btnPickVideo.setOnClickListener {
//
//            val intent = Intent(Intent.ACTION_GET_CONTENT)
//            intent.type = "video/*"
//
//            startActivityForResult(
//                Intent.createChooser(intent, "Select Video"),
//                PICK_VIDEO_REQUEST
//            )
//        }
//
//        btnAnalyze.setOnClickListener {
//
//            if (videoUri == null) {
//
//                Toast.makeText(
//                    this,
//                    "Please select video first",
//                    Toast.LENGTH_SHORT
//                ).show()
//
//                return@setOnClickListener
//            }
//
//            if (selectedCameraId == -1) {
//
//                Toast.makeText(
//                    this,
//                    "Please select camera",
//                    Toast.LENGTH_SHORT
//                ).show()
//
//                return@setOnClickListener
//            }
//
//            uploadVideo()
//        }
//    }
//
//    // ================= LOAD CAMERAS =================
//
//    private fun loadCameras() {
//
//        ApiClient.apiService.getCameras()
//            .enqueue(object : Callback<AllCameraResponse> {
//
//                override fun onResponse(
//                    call: Call<AllCameraResponse>,
//                    response: Response<AllCameraResponse>
//                ) {
//
//                    if (!response.isSuccessful || response.body() == null) {
//
//                        Toast.makeText(
//                            this@VideoAnalysisActivity,
//                            "Unable to load cameras",
//                            Toast.LENGTH_SHORT
//                        ).show()
//
//                        return
//                    }
//
//                    cameraList = response.body()?.cameras ?: emptyList()
//
//                    if (cameraList.isEmpty()) {
//
//                        Toast.makeText(
//                            this@VideoAnalysisActivity,
//                            "No cameras found",
//                            Toast.LENGTH_SHORT
//                        ).show()
//
//                        return
//                    }
//
//                    val cameraNames = cameraList.map {
//
//                        "${it.camera_name}"
//                    }
//
//                    val adapter = ArrayAdapter(
//                        this@VideoAnalysisActivity,
//                        android.R.layout.simple_spinner_item,
//                        cameraNames
//                    )
//
//                    adapter.setDropDownViewResource(
//                        android.R.layout.simple_spinner_dropdown_item
//                    )
//
//                    cameraSpinner.adapter = adapter
//
//                    cameraSpinner.onItemSelectedListener =
//                        object : AdapterView.OnItemSelectedListener {
//
//                            override fun onItemSelected(
//                                parent: AdapterView<*>?,
//                                view: View?,
//                                position: Int,
//                                id: Long
//                            ) {
//
//                                val camera = cameraList[position]
//
//                                selectedCameraId = camera.camera_id
//
//                                txtLocation.text =
//                                    "Location: ${camera.location}"
//                            }
//
//                            override fun onNothingSelected(parent: AdapterView<*>?) {
//
//                                selectedCameraId = -1
//                            }
//                        }
//                }
//
//                override fun onFailure(
//                    call: Call<AllCameraResponse>,
//                    t: Throwable
//                ) {
//
//                    Toast.makeText(
//                        this@VideoAnalysisActivity,
//                        t.message,
//                        Toast.LENGTH_SHORT
//                    ).show()
//                }
//            })
//    }
//
//    // ================= PICK VIDEO =================
//
//    override fun onActivityResult(
//        requestCode: Int,
//        resultCode: Int,
//        data: Intent?
//    ) {
//
//        super.onActivityResult(requestCode, resultCode, data)
//
//        if (requestCode == PICK_VIDEO_REQUEST &&
//            resultCode == Activity.RESULT_OK
//        ) {
//
//            videoUri = data?.data
//
//            videoUri?.let {
//
//                txtSelected.text =
//                    "Selected: ${getFileName(it)}"
//            }
//        }
//    }
//
//    // ================= GET FILE NAME =================
//
//    private fun getFileName(uri: Uri): String {
//
//        var fileName = "video.mp4"
//
//        val cursor = contentResolver.query(
//            uri,
//            null,
//            null,
//            null,
//            null
//        )
//
//        cursor?.use {
//
//            val index =
//                it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
//
//            if (it.moveToFirst() && index != -1) {
//
//                fileName = it.getString(index)
//            }
//        }
//
//        return fileName
//    }
//
//    // ================= UPLOAD VIDEO =================
//
//    private fun uploadVideo() {
//
//        progressBar.visibility = View.VISIBLE
//
//        txtResult.text = "Analyzing video..."
//
//        val uri = videoUri ?: return
//
//        try {
//
//            val inputStream =
//                contentResolver.openInputStream(uri)
//
//            val bytes = inputStream?.readBytes()
//
//            inputStream?.close()
//
//            if (bytes == null) {
//
//                progressBar.visibility = View.GONE
//
//                txtResult.text = "Failed to read video"
//
//                return
//            }
//
//            val requestBody: RequestBody =
//                bytes.toRequestBody(
//                    "video/mp4".toMediaTypeOrNull()
//                )
//
//            val videoPart =
//                MultipartBody.Part.createFormData(
//                    "video",
//                    getFileName(uri),
//                    requestBody
//                )
//
//            val cameraIdPart =
//                selectedCameraId.toString()
//                    .toRequestBody(
//                        "text/plain".toMediaTypeOrNull()
//                    )
//
//            ApiClient.apiService.analyzeVideo(
//                videoPart,
//                cameraIdPart
//            ).enqueue(object : Callback<AnalysisResponse> {
//
//                override fun onResponse(
//                    call: Call<AnalysisResponse>,
//                    response: Response<AnalysisResponse>
//                ) {
//
//                    progressBar.visibility = View.GONE
//
//                    if (!response.isSuccessful ||
//                        response.body() == null
//                    ) {
//
//                        txtResult.text =
//                            "Server Error: ${response.code()}"
//
//                        return
//                    }
//
//                    val result = response.body()!!
//
//                    val builder = StringBuilder()
//
//                    builder.append(
//                        "========== RESULT ==========\n\n"
//                    )
//
//                    builder.append(
//                        "Camera: ${result.camera}\n\n"
//                    )
//
//                    builder.append(
//                        "Location: ${result.location}\n\n"
//                    )
//
//                    builder.append(
//                        "Activity: ${result.activity}\n\n"
//                    )
//
//                    builder.append(
//                        "Confidence: ${result.confidence}%\n\n"
//                    )
//
//                    builder.append(
//                        "========== STUDENTS ==========\n\n"
//                    )
//
//                    if (!result.students.isNullOrEmpty()) {
//
//                        result.students.forEachIndexed { index, student ->
//
//                            builder.append(
//                                "Student ${index + 1}\n"
//                            )
//
//                            builder.append(
//                                "Name: ${student.studentName}\n"
//                            )
//
//                            builder.append(
//                                "Registration No: ${student.registrationNumber}\n"
//                            )
//
//                            builder.append(
//                                "Section: ${student.section}\n"
//                            )
//
//                            builder.append(
//                                "Semester: ${student.semester}\n"
//                            )
//
//                            builder.append(
//                                "\n-------------------------\n\n"
//                            )
//                        }
//
//                    } else {
//
//                        builder.append("No students detected")
//                    }
//
//                    txtResult.text = builder.toString()
//                }
//
//                override fun onFailure(
//                    call: Call<AnalysisResponse>,
//                    t: Throwable
//                ) {
//
//                    progressBar.visibility = View.GONE
//
//                    txtResult.text =
//                        "Error: ${t.message}"
//                }
//            })
//
//        } catch (e: Exception) {
//
//            progressBar.visibility = View.GONE
//
//            txtResult.text =
//                "Exception: ${e.message}"
//        }
//    }
//}


package com.example.fyp.activity

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.fyp.R
import com.example.fyp.api.ApiClient
import com.example.fyp.model.AllCameraResponse
import com.example.fyp.model.AnalysisResponse
import com.example.fyp.model.CameraModel
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class VideoAnalysisActivity : AppCompatActivity() {

    private lateinit var btnPickVideo: Button
    private lateinit var btnAnalyze: Button
    private lateinit var txtSelected: TextView
    private lateinit var txtResult: TextView
    private lateinit var txtLocation: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var cameraSpinner: Spinner
    private lateinit var videoPreview: VideoView

    private var videoUri: Uri? = null
    private var selectedCameraId: Int = -1

    private val PICK_VIDEO_REQUEST = 1001

    private var cameraList: List<CameraModel> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video_analysis)

        initViews()
        loadCameras()
        setupListeners()
    }

    // ================= INIT =================
    private fun initViews() {

        btnPickVideo = findViewById(R.id.btnPickVideo)
        btnAnalyze = findViewById(R.id.btnAnalyze)
        txtSelected = findViewById(R.id.txtSelected)
        txtResult = findViewById(R.id.txtResult)
        txtLocation = findViewById(R.id.txtLocation)
        progressBar = findViewById(R.id.progressBar)
        cameraSpinner = findViewById(R.id.cameraSpinner)

        videoPreview = findViewById(R.id.videoPreview)
    }

    // ================= LISTENERS =================
    private fun setupListeners() {

        btnPickVideo.setOnClickListener {

            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "video/*"

            startActivityForResult(
                Intent.createChooser(intent, "Select Video"),
                PICK_VIDEO_REQUEST
            )
        }

        btnAnalyze.setOnClickListener {

            if (videoUri == null) {
                Toast.makeText(this, "Please select video first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedCameraId == -1) {
                Toast.makeText(this, "Please select camera", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            uploadVideo()
        }
    }

    // ================= LOAD CAMERAS =================
    private fun loadCameras() {

        ApiClient.apiService.getCameras()
            .enqueue(object : Callback<AllCameraResponse> {

                override fun onResponse(
                    call: Call<AllCameraResponse>,
                    response: Response<AllCameraResponse>
                ) {

                    if (!response.isSuccessful || response.body() == null) {
                        Toast.makeText(
                            this@VideoAnalysisActivity,
                            "Unable to load cameras",
                            Toast.LENGTH_SHORT
                        ).show()
                        return
                    }

                    cameraList = response.body()?.cameras ?: emptyList()

                    val cameraNames = cameraList.map { it.camera_name }

                    val adapter = ArrayAdapter(
                        this@VideoAnalysisActivity,
                        android.R.layout.simple_spinner_item,
                        cameraNames
                    )

                    adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                    )

                    cameraSpinner.adapter = adapter

                    cameraSpinner.onItemSelectedListener =
                        object : AdapterView.OnItemSelectedListener {

                            override fun onItemSelected(
                                parent: AdapterView<*>?,
                                view: View?,
                                position: Int,
                                id: Long
                            ) {

                                val camera = cameraList[position]
                                selectedCameraId = camera.camera_id
                                txtLocation.text = "Location: ${camera.location}"
                            }

                            override fun onNothingSelected(parent: AdapterView<*>?) {
                                selectedCameraId = -1
                            }
                        }
                }

                override fun onFailure(call: Call<AllCameraResponse>, t: Throwable) {
                    Toast.makeText(this@VideoAnalysisActivity, t.message, Toast.LENGTH_SHORT).show()
                }
            })
    }

    // ================= PICK VIDEO =================
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_VIDEO_REQUEST && resultCode == Activity.RESULT_OK) {

            videoUri = data?.data

            videoUri?.let {

                txtSelected.text = "Selected: ${getFileName(it)}"

                // ================= VIDEO PREVIEW (FIXED STABLE) =================

                videoPreview.visibility = View.VISIBLE
                videoPreview.stopPlayback()

                val uri = it

                videoPreview.setVideoURI(uri)
                videoPreview.requestFocus()

                videoPreview.setOnPreparedListener { mp ->
                    mp.isLooping = true
                    videoPreview.start()
                }

                videoPreview.setOnErrorListener { _, _, _ ->
                    Toast.makeText(
                        this,
                        "Video preview failed",
                        Toast.LENGTH_SHORT
                    ).show()
                    true
                }

                videoPreview.setOnClickListener {

                    try {
                        if (videoPreview.isPlaying) {
                            videoPreview.pause()
                        } else {
                            videoPreview.start()
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }
        }
    }

    // ================= FILE NAME =================
    private fun getFileName(uri: Uri): String {

        var fileName = "video.mp4"

        val cursor = contentResolver.query(
            uri, null, null, null, null
        )

        cursor?.use {

            val index = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)

            if (it.moveToFirst() && index != -1) {
                fileName = it.getString(index)
            }
        }

        return fileName
    }

    // ================= UPLOAD VIDEO =================
    private fun uploadVideo() {

        progressBar.visibility = View.VISIBLE
        txtResult.text = "Analyzing video..."

        val uri = videoUri ?: return

        try {

            val inputStream = contentResolver.openInputStream(uri)
            val bytes = inputStream?.readBytes()
            inputStream?.close()

            if (bytes == null) {
                progressBar.visibility = View.GONE
                txtResult.text = "Failed to read video"
                return
            }

            val requestBody = bytes.toRequestBody("video/mp4".toMediaTypeOrNull())

            val videoPart = MultipartBody.Part.createFormData(
                "video",
                getFileName(uri),
                requestBody
            )

            val cameraIdPart =
                selectedCameraId.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            ApiClient.apiService.analyzeVideo(videoPart, cameraIdPart)
                .enqueue(object : Callback<AnalysisResponse> {

                    override fun onResponse(
                        call: Call<AnalysisResponse>,
                        response: Response<AnalysisResponse>
                    ) {

                        progressBar.visibility = View.GONE

                        if (!response.isSuccessful || response.body() == null) {
                            txtResult.text = "Server Error: ${response.code()}"
                            return
                        }

                        val result = response.body()!!

                        val builder = StringBuilder()

                        builder.append("========== RESULT ==========\n\n")
                        builder.append("Camera ID: ${result.cameraId}\n\n")
                        builder.append("Camera Name: ${result.cameraName}\n\n")
                        builder.append("Location: ${result.locationName}\n\n")
                        builder.append("Activity: ${result.activity}\n\n")
                        builder.append("Confidence: ${result.confidence}%\n\n")

                        txtResult.text = builder.toString()

                        Toast.makeText(
                            this@VideoAnalysisActivity,
                            "Video Uploaded Successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    override fun onFailure(call: Call<AnalysisResponse>, t: Throwable) {
                        progressBar.visibility = View.GONE
                        txtResult.text = "Error: ${t.message}"
                    }
                })

        } catch (e: Exception) {
            progressBar.visibility = View.GONE
            txtResult.text = "Exception: ${e.message}"
        }
    }
}