package com.shilpakala.app.helpers

import android.content.Context
import android.content.SharedPreferences

class SharedPrefHelper(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("ShilpaKalaPrefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_ARTISAN_NAME = "artisan_name"
        private const val KEY_WOOD_TYPE = "wood_type"
        private const val KEY_PRICE = "price"
        private const val KEY_SHOW_HANDMADE = "show_handmade"
        private const val KEY_SHOW_HERITAGE = "show_heritage"
    }

    fun saveArtisanName(name: String) = prefs.edit().putString(KEY_ARTISAN_NAME, name).apply()
    fun getArtisanName(): String = prefs.getString(KEY_ARTISAN_NAME, "") ?: ""

    fun saveWoodType(type: String) = prefs.edit().putString(KEY_WOOD_TYPE, type).apply()
    fun getWoodType(): String = prefs.getString(KEY_WOOD_TYPE, "Rosewood") ?: "Rosewood"

    fun savePrice(price: String) = prefs.edit().putString(KEY_PRICE, price).apply()
    fun getPrice(): String = prefs.getString(KEY_PRICE, "") ?: ""

    fun saveShowHandmadeBadge(show: Boolean) = prefs.edit().putBoolean(KEY_SHOW_HANDMADE, show).apply()
    fun showHandmadeBadge(): Boolean = prefs.getBoolean(KEY_SHOW_HANDMADE, true)

    fun saveShowHeritageBadge(show: Boolean) = prefs.edit().putBoolean(KEY_SHOW_HERITAGE, show).apply()
    fun showHeritageBadge(): Boolean = prefs.getBoolean(KEY_SHOW_HERITAGE, true)
}
