package com.example.retrofit2

import com.google.gson.annotations.SerializedName

// Data class này ánh xạ với các trường trong đối tượng JSON từ API
data class Category(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("images") val imageUrl: String, // Đổi tên "images" thành "imageUrl" cho dễ hiểu
    @SerializedName("description") val description: String
)
