//package com.example.myapplication
//
//import android.os.Bundle
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//import androidx.recyclerview.widget.LinearLayoutManager
//import androidx.recyclerview.widget.RecyclerView
//import com.example.myapplication.adapter.LauncherAdapter
//import com.example.myapplication.model.LauncherModel
//
//class MainActivity : AppCompatActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_top_launchers)
//
//        val recycler = findViewById<RecyclerView>(R.id.recyclerLaunchers)
//
//        val list = listOf(
//            LauncherModel("Nova Launcher", 4.8, R.drawable.aero),
//            LauncherModel("Microsoft Launcher", 4.6, R.drawable.aero),
//            LauncherModel("Smart Launcher", 4.5, R.drawable.aero),
//            LauncherModel("Niagara Launcher", 4.7, R.drawable.aero),
//            LauncherModel("Action Launcher", 4.4, R.drawable.aero),
//            LauncherModel("APUS Launcher", 4.3, R.drawable.aero),
//            LauncherModel("Pixel Launcher", 4.9, R.drawable.aero)
//        )
//
//        recycler.layoutManager = LinearLayoutManager(this)
//
//        recycler.adapter = LauncherAdapter(list) { item ->
//            Toast.makeText(this, item.name, Toast.LENGTH_SHORT).show()
//        }
//    }
//}