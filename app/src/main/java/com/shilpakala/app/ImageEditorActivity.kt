package com.shilpakala.app

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import com.shilpakala.app.databinding.ActivityImageEditorBinding
import com.shilpakala.app.helpers.BitmapOverlayHelper
import com.shilpakala.app.helpers.FileStorageHelper
import com.shilpakala.app.helpers.SharedPrefHelper
import java.io.File

class ImageEditorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImageEditorBinding
    private lateinit var prefHelper: SharedPrefHelper
    private var photoPath: String? = null
    private var savedBrandedPath: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageEditorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefHelper = SharedPrefHelper(this)
        photoPath = intent.getStringExtra(CameraActivity.EXTRA_PHOTO_PATH)

        if (photoPath == null) {
            Toast.makeText(this, "No photo found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        loadAndApplyOverlay()

        binding.btnRetake.setOnClickListener {
            finish()
        }

        binding.btnSaveBranded.setOnClickListener {
            saveBrandedPhoto()
        }

        binding.btnShareEditor.setOnClickListener {
            sharePhoto()
        }
    }

    private fun loadAndApplyOverlay() {
        val original = BitmapFactory.decodeFile(photoPath) ?: return
        val branded = BitmapOverlayHelper.addBrandingOverlay(
            context = this,
            original = original,
            artisanName = prefHelper.getArtisanName(),
            woodType = prefHelper.getWoodType(),
            price = prefHelper.getPrice(),
            showHandmade = prefHelper.showHandmadeBadge(),
            showHeritage = prefHelper.showHeritageBadge()
        )
        binding.ivEditorPhoto.setImageBitmap(branded)
    }

    private fun saveBrandedPhoto() {
        val original = BitmapFactory.decodeFile(photoPath) ?: return
        val branded = BitmapOverlayHelper.addBrandingOverlay(
            context = this,
            original = original,
            artisanName = prefHelper.getArtisanName(),
            woodType = prefHelper.getWoodType(),
            price = prefHelper.getPrice(),
            showHandmade = prefHelper.showHandmadeBadge(),
            showHeritage = prefHelper.showHeritageBadge()
        )
        savedBrandedPath = FileStorageHelper.saveBrandedBitmap(this, branded)
        if (savedBrandedPath != null) {
            Toast.makeText(this, getString(R.string.photo_saved), Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Failed to save photo", Toast.LENGTH_SHORT).show()
        }
    }

    private fun sharePhoto() {
        val pathToShare = savedBrandedPath ?: photoPath ?: return
        val file = File(pathToShare)
        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.provider", file)

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "image/jpeg"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_TEXT, "Handmade in Karnataka - Shilpa-Kala / ಶಿಲ್ಪಕಲಾ")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(intent, "Share via"))
    }
}
