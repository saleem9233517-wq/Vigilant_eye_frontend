package com.example.myapplication

import android.os.Bundle
import com.example.myapplication.adapter.AllWallpaperAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.WallpaperPreviewAdapter
import com.example.myapplication.model.WallpaperModel


class AllWallpapersActivity : AppCompatActivity() {


    private lateinit var recyclerView: RecyclerView


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_all_wallpapers)


        recyclerView =
            findViewById(R.id.recyclerWallpapers)


        val wallpapers =
            intent.getSerializableExtra("wallpapers")
                    as ArrayList<WallpaperModel>



        recyclerView.layoutManager =
            GridLayoutManager(
                this,
                2
            )
        recyclerView.addItemDecoration(
            SpacingItemDecoration(
                12
            )
        )



        recyclerView.adapter =
            AllWallpaperAdapter(
                wallpapers
            ) { wallpaper ->

                val intent =
                    android.content.Intent(
                        this,
                        WallpaperPreviewActivity::class.java
                    )

                if (wallpaper.imageRes != null) {
                    intent.putExtra(
                        "image_res",
                        wallpaper.imageRes
                    )
                }

                if (wallpaper.imageUri != null) {
                    intent.putExtra(
                        "image_uri",
                        wallpaper.imageUri.toString()
                    )
                }

                startActivity(intent)
            }
    }

}