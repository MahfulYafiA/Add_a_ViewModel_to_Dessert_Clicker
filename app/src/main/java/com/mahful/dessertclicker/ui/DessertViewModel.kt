package com.mahful.dessertclicker.ui

import androidx.lifecycle.ViewModel
import com.mahful.dessertclicker.data.Datasource
import com.mahful.dessertclicker.data.DessertUiState
import com.mahful.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DessertViewModel : ViewModel() {
    // List of all desserts
    private val allDesserts = Datasource.dessertList

    // UI state for the game
    private val _uiState = MutableStateFlow(DessertUiState())
    val dessertUiState: StateFlow<DessertUiState> = _uiState.asStateFlow()

    fun onDessertClicked() {
        // 1. Update desserts sold and revenue
        _uiState.update { currentState ->
            val dessertsSold = currentState.dessertsSold + 1
            val revenue = currentState.revenue + currentState.currentDessertPrice
            currentState.copy(
                dessertsSold = dessertsSold,
                revenue = revenue
            )
        }

        // 2. Determine if the dessert index should be updated
        updateDessertIndex()
    }

    private fun updateDessertIndex() {
        val currentDessertIndex = _uiState.value.currentDessertIndex
        val currentDessertsSold = _uiState.value.dessertsSold

        val nextDessertIndex = getNextDessertIndex(currentDessertIndex, currentDessertsSold)

        if (nextDessertIndex != currentDessertIndex) {
            val nextDessert = allDesserts[nextDessertIndex]
            _uiState.update { currentState ->
                currentState.copy(
                    currentDessertIndex = nextDessertIndex,
                    currentDessertImageId = nextDessert.imageId,
                    currentDessertPrice = nextDessert.price
                )
            }
        }
    }

    /**
     * Determine which dessert to show next.
     */
    private fun getNextDessertIndex(currentDessertIndex: Int, dessertsSold: Int): Int {
        var nextDessertIndex = currentDessertIndex
        var nextDessert = allDesserts[nextDessertIndex]

        while (dessertsSold >= nextDessert.startProductionAmount) {
            nextDessertIndex++

            if (nextDessertIndex >= allDesserts.size) {
                // Loop back to the first dessert after reaching the end
                return 0
            }
            nextDessert = allDesserts[nextDessertIndex]
        }
        return nextDessertIndex
    }
}