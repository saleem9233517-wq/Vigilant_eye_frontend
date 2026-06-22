package com.example.fyp.api


import com.example.fyp.activity.AddCameraRequest
import com.example.fyp.activity.AddCameraResponse
import com.example.fyp.model.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    // ================= LOGIN =================
    @POST("login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    // ================= PASSWORD =================
    @POST("update-password")
    fun changePassword(@Body request: ChangePasswordRequest): Call<ChangePasswordResponse>

    @POST("forgetPassword")
    fun forgetPassword(@Body request: ChangePasswordRequest): Call<Map<String, String>>

    // ================= PENALTIES =================
    @POST("penalties_by_user")
    fun getPenalties(@Body body: Map<String, Int>): Call<List<PenaltyModel>>

    @GET("get_fine_data")
    fun getFineData(): Call<FineResponse>


    @GET("pending_penalties")
    fun showAllPendingPenalties(): Call<PendingPenaltyResponse>

    @PUT("update_pending_penalties")
    fun updatePendingPenalty(
        @Body request: UpdateFineRequest
    ): Call<SimpleResponse>




    @POST("add_penalty")
    fun addPenalty(
        @Body body: PenaltyRequest
    ): Call<Void>

//    @POST("resolve_penalty")
//    fun resolvePenalty(
//        @Body request: ResolvePenaltyRequest
//    ): Call<SimpleResponse>

    @GET("resolved_penalties")
    fun getResolvedPenalties(): Call<List<PenaltyModel>>




    @PUT("resolve_penalty")
    fun resolvePenalty(
        @Body request: ResolvePenaltyRequest
    ): Call<SimpleResponse>

    @Multipart
    @POST("detect_activity")
    fun analyzeVideo(
        @Part video: MultipartBody.Part,
        @Part("camera_id") cameraId: RequestBody
    ): Call<AnalysisResponse>








    @GET("pending_penalties")
    fun getPendingPenalties(): Call<PendingPenaltyResponse>

    // ================= NOTIFICATIONS =================
    @POST("notifications_by_user")
    fun getStudentNotifications(@Body body: Map<String, String>): Call<NotificationResponse>

    @POST("notifications")
    fun getDCNotifications(@Body params: Map<String, Any>): Call<NotificationResponse>

    // ================= EXIT CONTROL =================
    @GET("guard/detections")
    fun detections_pending_not_allowed(): Call<List<ExitControlModel>>




//    @GET("pending_or_not_allowed")
//    fun getPendingOrNotAllowed():
//            Call<List<CombinedModel>>




    // ================= DC =================
    @GET("discipline_dashboard")
    fun getDashboard(): Call<DCDashboardResponse>



    // ================= CAMERA / ANALYTICS =================

    @GET("get_locations")
    fun getLocations(): Call<List<String>>

    @GET("camera_stats")
    fun getCameraStats(): Call<CameraStatsResponse>

    @GET("camera_overview")
    fun getCameraOverview(): Call<CameraStatsResponse>

    @GET("all_camera")
    fun getCameras(): Call<AllCameraResponse>



    // ================= RESOLVE PENALTY =================
//    @POST("resolve-penalty")
//    fun resolvePenalty(
//        @Body request: Map<String, Int>
//    ): Call<SimpleResponse>

    @GET("all_penalties")
    fun getAllPenalties(): Call<List<PenaltyModel>>

    @PUT("resolve_penalty")
    fun resolvePenalty(
        @Body body: Map<String, Any>
    ): Call<Map<String, Any>>



    @GET("all_penalties_grouped")
    fun getGroupedPenalties(): Call<GroupedPenaltyResponse>

    // ================= DETECTIONS =================
    @POST("add_penalty_to_detection")
    fun addPenaltyToDetection(@Body request: AddPenaltyRequest): Call<SimpleResponse>

    @POST("delete-wrong-detections")
    fun deleteWrongDetections(@Body request: DeleteRequest): Call<SimpleResponse>



    // ================= VIDEO =================




    // ================= ADMIN =================
    @GET("admin/dashboard_counts")
    fun getAdminDashboardCounts(): Call<DashboardCountsResponse>

    @POST("create_admin")
    fun createAdmin(@Body request: CreateAdminRequest): Call<CreateAdminResponse>

    @POST("add_committee_member")
    fun addCommitteeMember(@Body request: AddDCRequest): Call<AddDCResponse>

    @POST("remove_committee_member")
    fun removeCommitteeMember(@Body body: Map<String, String>): Call<RemoveResponse>

    @POST("remove_admin")
    fun removeAdmin(@Body body: Map<String, String>): Call<RemoveResponse>

    // ================= CAMERA MANAGEMENT =================
    @POST("add_camera")
    fun addCamera(
        @Body request: AddCameraRequest
    ): Call<AddCameraResponse>


    @POST("/remove_camera")
    fun removeCamera(
        @Body request: RemoveCameraRequest
    ): Call<RemoveCameraResponse>




    // ================= USER =================
    @GET("user/fetchLoggedInUser")
    fun getLoggedInUser(): Call<UserResponse>






    @GET("detections_without_penalty")
    fun getDetectionsWithoutPenalty(): Call<List<DetectionItem>>


    @POST("add_penalty")
    fun addPenalty(
        @Body request: Map<String, Any?>
    ): Call<SimpleResponse>


    @POST("remove_wrong_person")
    fun deleteWrongDetection(
        @Body request: DeleteRequest
    ): Call<SimpleResponse>
}