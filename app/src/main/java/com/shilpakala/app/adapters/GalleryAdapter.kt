package com.shilpakala.app.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.shilpakala.app.databinding.ItemGalleryBinding
import java.io.File

class GalleryAdapter(
    private val photos: MutableList<File>,
    private val listener: OnPhotoActionListener
) : RecyclerView.Adapter<GalleryAdapter.PhotoViewHolder>() {

    interface OnPhotoActionListener {
        fun onPhotoClick(file: File)
        fun onPhotoLongClick(file: File, position: Int)
        fun onShareClick(file: File)
    }

    inner class PhotoViewHolder(private val binding: ItemGalleryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(file: File, position: Int) {
            Glide.with(binding.root.context)
                .load(file)
                .centerCrop()
                .placeholder(android.R.color.darker_gray)
                .into(binding.ivGalleryItem)

            binding.root.setOnClickListener { listener.onPhotoClick(file) }
            binding.root.setOnLongClickListener {
                listener.onPhotoLongClick(file, position)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PhotoViewHolder {
        val binding = ItemGalleryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        val size = parent.width / 3
        binding.root.layoutParams = RecyclerView.LayoutParams(size, size)
        return PhotoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PhotoViewHolder, position: Int) {
        holder.bind(photos[position], position)
    }

    override fun getItemCount(): Int = photos.size
}
