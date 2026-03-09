package com.example.assignment.data.api

import com.example.assignment.data.model.ProductDataModelItem
import retrofit2.Response
import retrofit2.http.GET

interface ProductApi {
    @GET("products")
    suspend fun getProducts(): Response<List<ProductDataModelItem>>
}
