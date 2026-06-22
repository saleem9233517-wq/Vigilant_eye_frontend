package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.FavoriteAdapter


class FavoritesActivity : AppCompatActivity() {


    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FavoriteAdapter



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_favorites)



        recyclerView =
            findViewById(R.id.recyclerFavorites)



        // FAVORITE ADAPTER INITIALIZE
        adapter =
            FavoriteAdapter(
                FavoriteManager.getFavorites(this)
            )



        recyclerView.layoutManager =
            GridLayoutManager(
                this,
                2
            )



        recyclerView.adapter =
            adapter



    }

}