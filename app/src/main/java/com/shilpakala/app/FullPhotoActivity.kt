package com.shilpakala.app

import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.shilpakala.app.databinding.ActivityFullPhotoBinding

class FullPhotoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFullPhotoBinding

    companion object {
        const val EXTRA_PHOTO_URI = "photo_uri"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFullPhotoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val uriString = intent.getStringExtra(EXTRA_PHOTO_URI)
        if (uriString != null) {
            Glide.with(this)
                .load(Uri.parse(uriString))
                .into(binding.ivFullPhoto)
        }

        binding.btnClose.setOnClickListener { finish() }
    }
}
