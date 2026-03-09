package com.example.assignment.viewModel



import android.util.Log
import androidx.lifecycle.*
import com.example.assignment.data.Repository.ProductRepository
import com.example.assignment.data.model.ProductDataModelItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
class ProductViewModel : ViewModel() {
    private val productRepo = ProductRepository()

    val isLoading = MutableLiveData<Boolean>(true)
    val products = MutableLiveData<List<ProductDataModelItem>>()

    fun getProduct() {
        viewModelScope.launch(Dispatchers.IO) {
            isLoading.postValue(true)
            try {
                val response = productRepo.getProduct()
                if (response.isSuccessful) {
                    val data = response.body()
                    if (data != null) {
                        products.postValue(data)
                        Log.d("API_DATA", "SUCCESS: Found ${data.size} items")
                    }
                } else {
                    Log.e("API_ERROR", "HTTP Code: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("API_EXCEPTION", "Check Internet: ${e.message}")
            } finally {
                isLoading.postValue(false)
            }
        }
    }
}
