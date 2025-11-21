package com.example.retrofit2

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {
    // Sử dụng mutableStateOf để lưu trữ danh sách category
    // và tự động cập nhật UI khi có thay đổi
    val categories = mutableStateOf<List<Category>>(emptyList())
    val errorMessage = mutableStateOf("")

    init {
        // Gọi API ngay khi ViewModel được tạo
        fetchCategories()
    }

    private fun fetchCategories() {
        // Sử dụng viewModelScope để chạy coroutine an toàn trong ViewModel
        viewModelScope.launch {
            try {
                // Gọi phương thức từ APIService thông qua RetrofitClient
                categories.value = RetrofitClient.apiService.getCategories()
            } catch (e: Exception) {
                // Xử lý lỗi nếu có
                errorMessage.value = "Lỗi khi tải dữ liệu: ${e.message}"
            }
        }
    }
}
