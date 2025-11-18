package com.mahful.dessertclicker.data

import androidx.annotation.DrawableRes
import com.mahful.dessertclicker.R

/**
 * Data class that represents the current UI state of the Dessert Clicker game.
 */
data class DessertUiState(
    val revenue: Int = 0,
    val dessertsSold: Int = 0,
    @DrawableRes val currentDessertImageId: Int = R.drawable.cupcake,
    val currentDessertIndex: Int = 0,
    val currentDessertPrice: Int = 5 // Harga awal dessert pertama
)