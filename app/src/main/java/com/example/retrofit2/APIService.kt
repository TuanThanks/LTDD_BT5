package com.example.retrofit2

import retrofit2.http.GET

interface APIService {
    // Định nghĩa phương thức GET để lấy danh sách categories
    // "categories.php" là phần cuối của URL
    @GET("categories.php")
    suspend fun getCategories(): List<Category>
}
