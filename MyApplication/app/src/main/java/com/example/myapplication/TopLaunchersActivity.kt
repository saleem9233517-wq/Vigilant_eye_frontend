package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.app.adapter.LauncherAdapter
import com.example.myapplication.databinding.ActivityTopLaunchersBinding
import com.example.myapplication.model.LauncherModel

class TopLaunchersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTopLaunchersBinding
    private lateinit var adapter: LauncherAdapter

    private val list = ArrayList<LauncherModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTopLaunchersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
    }

    private fun setupRecycler() {

        list.add(LauncherModel(R.drawable.nova, "Nova Launcher"))
        list.add(LauncherModel(R.drawable.smart, "Smart Launcher"))
        list.add(LauncherModel(R.drawable.pixel, "Pixel Launcher"))
        list.add(LauncherModel(R.drawable.apus, "APUS Launcher"))
        list.add(LauncherModel(R.drawable.apex, "Apex Launcher"))
        list.add(LauncherModel(R.drawable.olauncher, "O Launcher"))
        list.add(LauncherModel(R.drawable.hios, "HiOS Launcher"))
        list.add(LauncherModel(R.drawable.yomo, "Yomo Launcher"))
        list.add(LauncherModel(R.drawable.poco, "Poco Launcher"))
        list.add(LauncherModel(R.drawable.go, "GO Launcher"))
        list.add(LauncherModel(R.drawable.solo, "Solo Launcher"))
        list.add(LauncherModel(R.drawable.adw, "ADW Launcher"))
        list.add(LauncherModel(R.drawable.niagara, "Niagara Launcher"))

        adapter = LauncherAdapter(list)

        binding.recyclerLaunchers.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerLaunchers.adapter = adapter
    }
}