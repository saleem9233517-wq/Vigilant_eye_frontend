package com.example.myapplication

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.ThemePreviewAdapter
import com.example.myapplication.model.ThemeModel

class AllThemesActivity : AppCompatActivity() {

    private lateinit var rvAllThemes: RecyclerView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_all_themes)


        rvAllThemes = findViewById(R.id.rvAllThemes)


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
            ),

            ThemeModel(
                "Dark Galaxy",
                R.drawable.theme_nebula
            ),

            ThemeModel(
                "Ocean Theme",
                R.drawable.theme_soft
            )

        )


        rvAllThemes.layoutManager =
            GridLayoutManager(
                this,
                2
            )


        rvAllThemes.adapter =
            ThemePreviewAdapter(themes){

                // theme click

            }

    }
}