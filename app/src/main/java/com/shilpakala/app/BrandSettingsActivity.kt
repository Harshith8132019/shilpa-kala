package com.shilpakala.app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.shilpakala.app.databinding.ActivityBrandSettingsBinding
import com.shilpakala.app.helpers.SharedPrefHelper

class BrandSettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBrandSettingsBinding
    private lateinit var prefHelper: SharedPrefHelper

    private val woodTypes = listOf(
        "Rosewood / ಶೀಶಮ",
        "Sandalwood / ಶ್ರೀಗಂಧ",
        "Teak / ತೇಗ",
        "Other / ಇತರೆ"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBrandSettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        prefHelper = SharedPrefHelper(this)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, woodTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerWoodType.adapter = adapter

        loadSavedSettings()

        binding.btnSaveSettings.setOnClickListener {
            saveSettings()
        }

        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun loadSavedSettings() {
        binding.etArtisanName.setText(prefHelper.getArtisanName())
        binding.etPrice.setText(prefHelper.getPrice())
        binding.cbShowHandmade.isChecked = prefHelper.showHandmadeBadge()
        binding.cbShowHeritage.isChecked = prefHelper.showHeritageBadge()

        val woodIndex = woodTypes.indexOfFirst {
            it.startsWith(prefHelper.getWoodType())
        }.coerceAtLeast(0)
        binding.spinnerWoodType.setSelection(woodIndex)
    }

    private fun saveSettings() {
        val name = binding.etArtisanName.text.toString().trim()
        val price = binding.etPrice.text.toString().trim()
        val woodType = binding.spinnerWoodType.selectedItem.toString()
        val showHandmade = binding.cbShowHandmade.isChecked
        val showHeritage = binding.cbShowHeritage.isChecked

        prefHelper.saveArtisanName(name)
        prefHelper.savePrice(price)
        prefHelper.saveWoodType(woodType)
        prefHelper.saveShowHandmadeBadge(showHandmade)
        prefHelper.saveShowHeritageBadge(showHeritage)

        Toast.makeText(this, getString(R.string.settings_saved), Toast.LENGTH_SHORT).show()
        finish()
    }
}
