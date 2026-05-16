package com.shilpakala.app

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.shilpakala.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        binding.cardCapture.setOnClickListener {
            startActivity(Intent(this, CameraActivity::class.java))
        }
        binding.cardGallery.setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }
        binding.cardBrandSettings.setOnClickListener {
            startActivity(Intent(this, BrandSettingsActivity::class.java))
        }
        binding.cardShare.setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }
    }
}
