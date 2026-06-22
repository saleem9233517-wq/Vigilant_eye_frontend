package com.example.myapplication.model

import android.net.Uri
import java.io.Serializable


data class WallpaperModel(

    val imageRes: Int? = null,

    val imageUri: Uri? = null

) : Serializable