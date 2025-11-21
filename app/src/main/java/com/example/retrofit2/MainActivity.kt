package com.example.retrofit2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.retrofit2.ui.theme.Retrofit2Theme

class MainActivity : ComponentActivity() {
    // Khởi tạo ViewModel
    private val categoryViewModel by viewModels<CategoryViewModel>()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Retrofit2Theme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Json") },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                ) { innerPadding ->
                    // Truyền danh sách categories từ ViewModel vào Composable
                    CategoryScreen(
                        modifier = Modifier.padding(innerPadding),
                        categories = categoryViewModel.categories.value
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryScreen(modifier: Modifier = Modifier, categories: List<Category>) {
    // LazyVerticalGrid dùng để hiển thị danh sách dạng lưới một cách hiệu quả
    LazyVerticalGrid(
        columns = GridCells.Fixed(3), // Hiển thị 3 cột
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp), // Khoảng cách dọc giữa các item
        horizontalArrangement = Arrangement.spacedBy(8.dp) // Khoảng cách ngang
    ) {
        items(categories) { category ->
            CategoryItem(category = category)
        }
    }
}

@Composable
fun CategoryItem(category: Category) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f), // Đảm bảo item là hình vuông
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // AsyncImage từ thư viện Coil để tải ảnh từ URL
            AsyncImage(
                model = category.imageUrl,
                contentDescription = "Image for ${category.name}",
                modifier = Modifier
                    .weight(1f) // Chiếm phần lớn không gian
                    .fillMaxWidth()
                    .padding(4.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop // Cắt ảnh để vừa với khung
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = category.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}
