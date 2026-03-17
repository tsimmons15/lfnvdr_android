package com.example.nutritiontracker.ui.viewmodel

import com.example.nutritiontracker.data.repository.IngredientRepository
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nutritiontracker.data.api.ApiResult
import com.example.nutritiontracker.domain.model.ingredients.Ingredient
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IngredientViewModel @Inject constructor(
    private val repository: IngredientRepository
) : ViewModel() {

    private val _state =
        MutableStateFlow<ApiResult<Ingredient>?>(null)

    val state: StateFlow<ApiResult<Ingredient>?> =
        _state

    fun onBarcodeDetected(barcode: String) {
        Log.d("ANALYZER_DEBUG", "Barcode detected: $barcode")
        
        viewModelScope.launch {

            _state.value = repository.lookupBarcode(barcode)

        }
    }
}