package com.example.photogalleryapp

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var largeImageView: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Taphanatu Sesay - Photo Gallery"

        largeImageView = findViewById(R.id.largeImageView)

        val image1: ImageView = findViewById(R.id.image1)
        val image2: ImageView = findViewById(R.id.image2)
        val image3: ImageView = findViewById(R.id.image3)
        val image4: ImageView = findViewById(R.id.image4)
        val image5: ImageView = findViewById(R.id.image5)
        val image6: ImageView = findViewById(R.id.image6)

        image1.setOnClickListener {
            largeImageView.setImageResource(R.drawable.photo1)
        }

        image2.setOnClickListener {
            largeImageView.setImageResource(R.drawable.photo2)
        }

        image3.setOnClickListener {
            largeImageView.setImageResource(R.drawable.photo3)
        }

        image4.setOnClickListener {
            largeImageView.setImageResource(R.drawable.photo4)
        }

        image5.setOnClickListener {
            largeImageView.setImageResource(R.drawable.photo5)
        }

        image6.setOnClickListener {
            largeImageView.setImageResource(R.drawable.photo6)
        }
    }
}