// in file: ui/NewsListScreen.kt

package com.myawesomegames.tazzakhabar.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.myawesomegames.tazzakhabar.R
import java.text.SimpleDateFormat
import java.util.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.myawesomegames.tazzakhabar.data.ArticleHolder


@Composable
fun NewsListScreen(
    topic: String,
    category: String,
    navController: NavController,
    // Each page now creates its own unique, independent ViewModel
    newsListViewModel: NewsListViewModel = viewModel(key = category)
) {
    LaunchedEffect(key1 = category) { // Keyed only to category now
        newsListViewModel.loadNews(topic, category)
    }

    val state by newsListViewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (state.articles.isEmpty()) {
            Text("No articles found for this category.", modifier = Modifier.align(Alignment.Center))
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
                items(state.articles) { article ->
                    ArticleCard(
                        article = article,
                        onClick = {
                            // 1. Put the selected article in the holder
                            ArticleHolder.article = article
                            // 2. Navigate to the detail screen without any arguments
                            navController.navigate("news_detail")
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ArticleCard(article: Article, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        // Use a Row to place the image and text side-by-side
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Column for the text content
            Column(
                modifier = Modifier
                    .weight(1f) // Text takes up the available space
                    .padding(end = 8.dp)
            ) {
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = article.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = article.source_domain,
                        style = MaterialTheme.typography.labelSmall
                    )
                    val formattedDate = article.published_timestamp?.let {
                        val sdf = SimpleDateFormat("dd MMM", Locale.getDefault())
                        sdf.format(it)
                    } ?: ""
                    Text(
                        text = formattedDate,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

            // Image loaded by Coil
            AsyncImage(
                model = article.image_url,
                contentDescription = article.title,
                // Use the placeholder we added
                placeholder = painterResource(id = R.drawable.ic_placeholder),
                error = painterResource(id = R.drawable.ic_placeholder),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(88.dp)
                    .clip(RoundedCornerShape(8.dp)) // Rounded corners
            )
        }
    }
}