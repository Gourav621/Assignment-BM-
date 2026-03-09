package com.example.assignment.data.Repository

import com.example.assignment.data.api.ApiClient

class  ProductRepository {
    suspend fun getProduct()= ApiClient.api.getProducts()

}
