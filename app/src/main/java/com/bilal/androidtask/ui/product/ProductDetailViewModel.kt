package com.bilal.androidtask.ui.product

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bilal.androidtask.data.model.Product
import com.bilal.androidtask.data.repository.ProductRepository
import com.bilal.androidtask.ui.utils.Resource
import kotlinx.coroutines.launch

class ProductDetailViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _product = MutableLiveData<Resource<Product>>()
    val product: LiveData<Resource<Product>> = _product

    fun fetchProduct() {
        viewModelScope.launch {
            _product.value = Resource.Loading()
            try {
                val response = repository.getProduct("6701", "253620")
                _product.value = Resource.Success(response.data)
            } catch (e: Exception) {
                _product.value = Resource.Error(e.message ?: "Unknown error")
            }
        }
    }
}