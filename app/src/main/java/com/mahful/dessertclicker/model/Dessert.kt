package com.mahful.dessertclicker.model

import androidx.annotation.DrawableRes

/**
 * Data class for a single dessert.
 */
data class Dessert(
    @DrawableRes val imageId: Int,
    val price: Int,
    val startProductionAmount: Int
)