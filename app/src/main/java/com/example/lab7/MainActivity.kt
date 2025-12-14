package com.example.lab7

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Списки данных
        val countryName = listOf(
            "Italy", "Germany", "Kyrgyzstan", "France", "Japan",
            "Brazil", "Canada", "Australia", "India", "Egypt"
        )

        val countryCapital = listOf(
            "Rome", "Berlin", "Bishkek", "Paris", "Tokyo",
            "Brasília", "Ottawa", "Canberra", "New Delhi", "Cairo"
        )

        val countryDetail = listOf(
            "Famous for pizza, pasta and ancient history",
            "Known for engineering, beer and Oktoberfest",
            "Beautiful mountains and nomadic culture",
            "City of love, fashion and the Eiffel Tower",
            "Land of sushi, anime and advanced technology",
            "Home of samba, football and Amazon rainforest",
            "Vast wilderness, maple syrup and polite people",
            "Kangaroos, beaches and the Sydney Opera House",
            "Incredible diversity, spices and Taj Mahal",
            "Ancient pyramids, Nile River and pharaohs"
        )

        val countryFlag = listOf(
            R.drawable.italy_flag,
            R.drawable.german_flag,
            R.drawable.kyrg_flag,
            R.drawable.france_flag,   // добавьте эти флаги в res/drawable
            R.drawable.japan_flag,
            R.drawable.brazil_flag,
            R.drawable.canada_flag,
            R.drawable.australia_flag,
            R.drawable.india_flag,
            R.drawable.egypt_flag
        )

        recyclerView.adapter = CountryAdapter(
            countryName = countryName,
            countryDetail = countryDetail,
            countryCapital = countryCapital,
            countryFlag = countryFlag,
            context = this
        )
    }
}