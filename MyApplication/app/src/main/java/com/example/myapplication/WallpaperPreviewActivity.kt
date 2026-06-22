package com.example.myapplication

import com.yalantis.ucrop.UCrop
import java.io.File
import android.app.WallpaperManager
import android.content.ContentValues
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.example.myapplication.model.WallpaperModel
import com.google.android.material.button.MaterialButton
import java.io.FileOutputStream
import java.io.OutputStream


class WallpaperPreviewActivity : AppCompatActivity() {

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )


        if(requestCode == UCrop.REQUEST_CROP &&
            resultCode == RESULT_OK
        ){

            val resultUri =
                UCrop.getOutput(data!!)


            if(resultUri != null){


                imageUri = resultUri


                val inputStream =
                    contentResolver.openInputStream(resultUri)


                bitmap =
                    BitmapFactory.decodeStream(inputStream)


                inputStream?.close()



                // IMPORTANT
                // crop image ko screen par show karo

                imgWallpaper.setImageBitmap(bitmap)



                Toast.makeText(
                    this,
                    "Crop Done ✅",
                    Toast.LENGTH_SHORT
                ).show()

            }

        }

    }
    private fun getDrawableUri(): Uri {

        val bitmap =
            BitmapFactory.decodeResource(
                resources,
                imageRes
            )


        val file =
            File(
                cacheDir,
                "drawable_wallpaper.jpg"
            )


        val outputStream =
            FileOutputStream(file)


        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            100,
            outputStream
        )


        outputStream.flush()
        outputStream.close()


        return Uri.fromFile(file)

    }


    private var imageRes: Int = 0

    private var imageUri: Uri? = null


    private lateinit var bitmap: Bitmap

    private lateinit var imgWallpaper: ImageView



    private fun saveImageToGallery(bitmap: Bitmap) {


        val filename =
            "Wallpaper_${System.currentTimeMillis()}.jpg"


        var outputStream: OutputStream? = null


        try {


            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {


                val resolver = contentResolver


                val values =
                    ContentValues().apply {


                        put(
                            MediaStore.MediaColumns.DISPLAY_NAME,
                            filename
                        )


                        put(
                            MediaStore.MediaColumns.MIME_TYPE,
                            "image/jpeg"
                        )


                        put(
                            MediaStore.MediaColumns.RELATIVE_PATH,
                            "Pictures/Wallpapers"
                        )

                    }



                val uri =
                    resolver.insert(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        values
                    )



                if(uri != null){

                    outputStream =
                        resolver.openOutputStream(uri)

                }



            }
            else {



                val directory =
                    android.os.Environment
                        .getExternalStoragePublicDirectory(
                            android.os.Environment.DIRECTORY_PICTURES
                        )



                val file =
                    java.io.File(
                        directory,
                        filename
                    )



                outputStream =
                    java.io.FileOutputStream(file)


            }




            outputStream?.let {



                bitmap.compress(
                    Bitmap.CompressFormat.JPEG,
                    100,
                    it
                )


                it.flush()


            }





            Toast.makeText(
                this,
                "Image Saved ✔",
                Toast.LENGTH_SHORT
            ).show()



        }
        catch(e:Exception){


            e.printStackTrace()


            Toast.makeText(
                this,
                "Save Failed ❌",
                Toast.LENGTH_SHORT
            ).show()


        }
        finally {


            try {

                outputStream?.close()

            }
            catch(e:Exception){

                e.printStackTrace()

            }


        }


    }
    private fun shareWallpaper() {

        try {


            val file =
                File(
                    cacheDir,
                    "share_wallpaper.jpg"
                )


            val outputStream =
                FileOutputStream(file)


            bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                100,
                outputStream
            )


            outputStream.flush()
            outputStream.close()



            val uri =
                FileProvider.getUriForFile(
                    this,
                    "${packageName}.provider",
                    file
                )



            val intent =
                Intent(Intent.ACTION_SEND)


            intent.type =
                "image/*"



            intent.putExtra(
                Intent.EXTRA_STREAM,
                uri
            )


            intent.addFlags(
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )


            startActivity(
                Intent.createChooser(
                    intent,
                    "Share Wallpaper"
                )
            )


        }
        catch(e:Exception){


            e.printStackTrace()


            Toast.makeText(
                this,
                "Share Failed",
                Toast.LENGTH_SHORT
            ).show()

        }

    }
    private fun loadWallpaper() {

        try {


            // Gallery Image

            if (imageUri != null) {


                val inputStream =
                    contentResolver.openInputStream(imageUri!!)


                bitmap =
                    BitmapFactory.decodeStream(inputStream)
                        ?: throw Exception("Bitmap load failed")


                inputStream?.close()



                imgWallpaper.setImageBitmap(bitmap)


            }


            // Drawable Image

            else if (imageRes != 0) {


                bitmap =
                    BitmapFactory.decodeResource(
                        resources,
                        imageRes
                    )



                imgWallpaper.setImageBitmap(bitmap)


            }


            // Default Image

            else {


                bitmap =
                    BitmapFactory.decodeResource(
                        resources,
                        R.drawable.wallpaper
                    )


                imgWallpaper.setImageBitmap(bitmap)


            }


        } catch (e: Exception) {


            e.printStackTrace()



            Toast.makeText(
                this,
                "Wallpaper load failed",
                Toast.LENGTH_SHORT
            ).show()



            bitmap =
                BitmapFactory.decodeResource(
                    resources,
                    R.drawable.wallpaper
                )


            imgWallpaper.setImageBitmap(bitmap)


        }

    }


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_wallpaper_preview)



        imgWallpaper =
            findViewById(R.id.imgWallpaper)


        val btnBack =
            findViewById<ImageView>(R.id.btnBack)

        val btnShare =
            findViewById<ImageView>(R.id.btnShare)

        val btnFav =
            findViewById<ImageView>(R.id.btnFav)

        val btnApply =
            findViewById<MaterialButton>(R.id.btnApply)


        val btnSave =
            findViewById<ImageView>(R.id.btnSave)

        val btnLock =
            findViewById<ImageView>(R.id.btnLock)

        val btnEdit =
            findViewById<ImageView>(R.id.btnEdit)
        // CROP BUTTON

        // LOAD IMAGE BOTH TYPES

        loadWallpaper()


        // CROP BUTTON

        btnEdit.setOnClickListener {


            val sourceUri: Uri?


            if(imageUri != null){


                // Gallery image
                sourceUri = imageUri


            }
            else if(imageRes != 0){


                // Drawable image
                sourceUri = getDrawableUri()


            }
            else{


                Toast.makeText(
                    this,
                    "Image not available",
                    Toast.LENGTH_SHORT
                ).show()


                return@setOnClickListener

            }



            val destinationUri =
                Uri.fromFile(
                    File(
                        cacheDir,
                        "crop_${System.currentTimeMillis()}.jpg"
                    )
                )



            UCrop.of(
                sourceUri!!,
                destinationUri
            )
                .withAspectRatio(
                    9f,
                    16f
                )
                .withMaxResultSize(
                    1080,
                    1920
                )
                .start(this)


        }
        val btnDetails =
            findViewById<ImageView>(R.id.btnDetails)


        // GET IMAGE DATA

        imageRes =
            intent.getIntExtra(
                "image_res",
                0
            )


        imageUri =
            intent.getStringExtra(
                "image_uri"
            )?.let {

                Uri.parse(it)

            }


        // LOAD IMAGE BOTH TYPES

        loadWallpaper()


        // BACK

        btnBack.setOnClickListener {

            finish()

        }


        // SHARE

        btnShare.setOnClickListener {

            shareWallpaper()

        }


        // FAVORITE

        // FAVORITE

        var isFav = false


        btnFav.setOnClickListener {


            val wallpaper =

                if (imageUri != null) {


                    WallpaperModel(
                        imageUri = imageUri
                    )


                } else {


                    WallpaperModel(
                        imageRes = imageRes
                    )

                }



            if (!isFav) {


                // SAVE FAVORITE

                FavoriteManager.addFavorite(
                    this,
                    wallpaper
                )


                isFav = true


                btnFav.setImageResource(
                    R.drawable.favrt
                )


                Toast.makeText(
                    this,
                    "Added to Favorites ❤️",
                    Toast.LENGTH_SHORT
                ).show()



            } else {



                // REMOVE FAVORITE

                FavoriteManager.removeFavorite(
                    this,
                    wallpaper
                )


                isFav = false


                btnFav.setImageResource(
                    R.drawable.favorite
                )


                Toast.makeText(
                    this,
                    "Removed from Favorites",
                    Toast.LENGTH_SHORT
                ).show()


            }


        }


        // APPLY WALLPAPER

        btnApply.setOnClickListener {


            try {


                val wm =
                    WallpaperManager.getInstance(this)



                wm.setBitmap(bitmap)



                Toast.makeText(
                    this,
                    "Wallpaper Applied",
                    Toast.LENGTH_SHORT
                ).show()


            } catch (e: Exception) {


                Toast.makeText(
                    this,
                    "Failed",
                    Toast.LENGTH_SHORT
                ).show()


            }


        }


        // SAVE

        btnSave.setOnClickListener {


            saveImageToGallery(bitmap)



        }


        // LOCK SCREEN

        btnLock.setOnClickListener {


            try {


                val wm =
                    WallpaperManager.getInstance(this)



                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {


                    wm.setBitmap(
                        bitmap,
                        null,
                        true,
                        WallpaperManager.FLAG_LOCK
                    )


                    Toast.makeText(
                        this,
                        "Lock Screen Set",
                        Toast.LENGTH_SHORT
                    ).show()


                }


            } catch (e: Exception) {


                Toast.makeText(
                    this,
                    "Failed",
                    Toast.LENGTH_SHORT
                ).show()

            }


        }





        btnDetails.setOnClickListener {

            AlertDialog.Builder(this)

                .setTitle("Wallpaper Details")

                .setMessage(
                    """
            📱 Resolution: 1080 x 1920
            
            🎨 Quality: HD / 4K
            
            📂 Category: Mobile Wallpaper
            
            💾 Size: High Quality
            
            
            """.trimIndent()
                )

                .setPositiveButton(
                    "OK",
                    null
                )

                .show()

        }


    }
}