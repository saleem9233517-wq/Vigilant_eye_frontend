package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.widget.TextView
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.ThemePreviewAdapter
import com.example.myapplication.adapter.WallpaperPreviewAdapter
import com.example.myapplication.model.ThemeModel
import com.example.myapplication.model.WallpaperModel
import com.google.android.material.bottomnavigation.BottomNavigationView


class ThemesActivity : AppCompatActivity() {


    private lateinit var rvWallpaperPreview: RecyclerView
    private lateinit var rvThemes: RecyclerView
    private lateinit var txtWallpaperCount: TextView


    private val wallpapers = ArrayList<WallpaperModel>()

    private lateinit var wallpaperAdapter: WallpaperPreviewAdapter

    private lateinit var btnBack: ImageView
    private lateinit var btnSearch: ImageView


    // FIXED: Button changed to View
    private lateinit var btnExplore: View

    private lateinit var btnFavorite: View
    private lateinit var btnSelectGallery: View
    private lateinit var btnLauncher: View

    private lateinit var btnThemes: View



    private var selectedGalleryImage: Uri? = null



    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->

            if (uri != null) {


                val intent =
                    Intent(
                        this,
                        WallpaperPreviewActivity::class.java
                    )


                intent.putExtra(
                    "image_uri",
                    uri.toString()
                )


                startActivity(intent)


            }

        }




    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_themes)


        initViews()
        btnThemes =
            findViewById(R.id.btnThemes)

        txtWallpaperCount =
            findViewById(R.id.txtWallpaperCount)
        setupWallpaperPreview()
        txtWallpaperCount.text =
            "${wallpapers.size} high-res backgrounds"

        setupThemes()

        setupClicks()

        setupBottomNavigation()

    }





    private fun initViews(){


        rvWallpaperPreview =
            findViewById(R.id.rvWallpaperPreview)


        rvThemes =
            findViewById(R.id.rvThemes)



        btnBack =
            findViewById(R.id.btnBack)



        btnSearch =
            findViewById(R.id.btnSearch)




        btnExplore =
            findViewById(R.id.btnExplore)

        btnFavorite =
            findViewById(R.id.btnFavorite)



        btnSelectGallery =
            findViewById(R.id.btnSelectGallery)
        btnThemes.setOnClickListener {

            val intent =
                Intent(
                    this,
                    AllThemesActivity::class.java
                )

            startActivity(intent)

        }


        btnLauncher =
            findViewById(R.id.btnLauncher)

    }







    private fun setupWallpaperPreview() {

        wallpapers.add(WallpaperModel(imageRes = R.drawable.w1))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w2))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w3))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w4))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w10))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w5))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w6))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w9))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w2))
        wallpapers.add(WallpaperModel(imageRes = R.drawable.w3))


        rvWallpaperPreview.layoutManager =
            LinearLayoutManager(
                this,
                LinearLayoutManager.HORIZONTAL,
                false
            )

        wallpaperAdapter =
            WallpaperPreviewAdapter(wallpapers) { wallpaper ->


                val intent =
                    Intent(
                        this,
                        WallpaperPreviewActivity::class.java
                    )


                // Gallery image
                if (wallpaper.imageUri != null) {

                    intent.putExtra(
                        "image_uri",
                        wallpaper.imageUri.toString()
                    )

                }


                // Drawable image
                if (wallpaper.imageRes != null) {

                    intent.putExtra(
                        "image_res",
                        wallpaper.imageRes
                    )

                }


                startActivity(intent)

            }

        rvWallpaperPreview.adapter = wallpaperAdapter
    }









    private fun setupThemes(){


        val themes = arrayListOf(


            ThemeModel(
                "Nebula Flow",
                R.drawable.theme_nebula
            ),


            ThemeModel(
                "Soft Glitch",
                R.drawable.theme_soft
            ),


            ThemeModel(
                "Aurora Light",
                R.drawable.theme_nebula
            ),


            ThemeModel(
                "Crystal UI",
                R.drawable.theme_soft
            )

        )



        rvThemes.layoutManager =
            GridLayoutManager(
                this,
                2
            )



        rvThemes.adapter =
            ThemePreviewAdapter(themes){ theme ->


                Toast.makeText(
                    this,
                    "${theme.name} selected",
                    Toast.LENGTH_SHORT
                ).show()


            }


    }








    private fun setupClicks(){



        btnBack.setOnClickListener {

            finish()

        }




        btnSearch.setOnClickListener {


            Toast.makeText(
                this,
                "Search clicked",
                Toast.LENGTH_SHORT
            ).show()

        }




        btnExplore.setOnClickListener {


            val intent = Intent(
                this,
                AllWallpapersActivity::class.java
            )


            intent.putExtra(
                "wallpapers",
                wallpapers
            )


            startActivity(intent)





        }

        btnFavorite.setOnClickListener {

            val intent = Intent(this, FavoritesActivity::class.java)
            startActivity(intent)

        }







        btnSelectGallery.setOnClickListener {


            galleryLauncher.launch("image/*")


        }








        // OPEN TOP LAUNCHER SCREEN

        btnLauncher.setOnClickListener {


            val intent =
                Intent(
                    this,
                    TopLaunchersActivity::class.java
                )


            startActivity(intent)


        }


    }









    private fun setupBottomNavigation(){



        val bottomNav =
            findViewById<BottomNavigationView>(
                R.id.bottomNav
            )



        bottomNav.selectedItemId =
            R.id.nav_themes




        bottomNav.setOnItemSelectedListener {


            when(it.itemId){



                R.id.nav_home -> {


                    Toast.makeText(
                        this,
                        "Home",
                        Toast.LENGTH_SHORT
                    ).show()


                    true

                }




                R.id.nav_themes -> {


                    true

                }





                R.id.nav_wallpaper -> {


                    val intent =
                        Intent(
                            this,
                            AllWallpapersActivity::class.java
                        )


                    intent.putExtra(
                        "wallpapers",
                        wallpapers
                    )


                    startActivity(intent)


                    true

                }





                R.id.nav_profile -> {


                    Toast.makeText(
                        this,
                        "Profile",
                        Toast.LENGTH_SHORT
                    ).show()


                    true

                }





                else -> false

            }


        }


    }


}