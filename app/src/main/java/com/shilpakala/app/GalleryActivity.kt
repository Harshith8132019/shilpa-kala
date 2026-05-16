package com.shilpakala.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.shilpakala.app.adapters.GalleryAdapter
import com.shilpakala.app.databinding.ActivityGalleryBinding
import com.shilpakala.app.helpers.FileStorageHelper
import java.io.File

class GalleryActivity : AppCompatActivity(), GalleryAdapter.OnPhotoActionListener {

    private lateinit var binding: ActivityGalleryBinding
    private lateinit var adapter: GalleryAdapter
    private val photos = mutableListOf<File>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGalleryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { finish() }

        adapter = GalleryAdapter(photos, this)
        binding.rvGallery.layoutManager = GridLayoutManager(this, 3)
        binding.rvGallery.adapter = adapter

        loadPhotos()
    }

    override fun onResume() {
        super.onResume()
        loadPhotos()
    }

    private fun loadPhotos() {
        photos.clear()
        val dir = FileStorageHelper.getShilpaKalaDir(this)
        dir.listFiles { f -> f.extension.lowercase() in listOf("jpg", "jpeg", "png") }
            ?.sortedByDescending { it.lastModified() }
            ?.let { photos.addAll(it) }

        adapter.notifyDataSetChanged()
        binding.tvEmptyGallery.visibility = if (photos.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onPhotoClick(file: File) {
        val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.provider", file)
        val intent = Intent(this, FullPhotoActivity::class.java).apply {
            putExtra(FullPhotoActivity.EXTRA_PHOTO_URI, uri.toString())
        }
        startActivity(intent)
    }

    override fun onPhotoLongClick(file: File, position: Int) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.delete_confirm))
            .setPositiveButton(getString(R.string.delete)) { _, _ ->
                if (file.delete()) {
                    photos.removeAt(position)
                    adapter.notifyItemRemoved(position)
                    adapter.notifyItemRangeChanged(position, photos.size)
                    if (photos.isEmpty()) binding.tvEmptyGallery.visibility = View.VISIBLE
                }
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .show()
    }

    override fun onShareClick(file: File) {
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
