package com.example.c37c.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.c37c.model.ProductModel
import com.example.c37c.repository.ProductRepository

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {
    private val _product = MutableLiveData<ProductModel?>()
    val product: LiveData<ProductModel?> get() = _product

    private val _allProducts = MutableLiveData<List<ProductModel>>()
    val allProducts: LiveData<List<ProductModel>> get() = _allProducts

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> get() = _loading

    fun addProduct(model: ProductModel, callback: (Boolean, String) -> Unit) {
        repository.addProduct(model, callback)
    }

    fun updateProduct(productId: String, data: MutableMap<String, Any?>, callback: (Boolean, String) -> Unit) {
        repository.updateProduct(productId, data, callback)
    }

    fun deleteProduct(productId: String, callback: (Boolean, String) -> Unit) {
        repository.deleteProduct(productId, callback)
    }

    fun getProductById(productId: String) {
        repository.getProductById(productId) { data, success, _ ->
            if (success) _product.postValue(data)
        }
    }

    fun getAllProduct() {
        _loading.postValue(true)
        repository.getAllProducts { data, success, _ ->
            _loading.postValue(false)
            if (success) _allProducts.postValue(data ?: emptyList())
            else _allProducts.postValue(emptyList())
        }
    }
}
