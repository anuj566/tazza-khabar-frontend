// in file: ui/NewsListViewModel.kt

package com.myawesomegames.tazzakhabar.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope // Corrected import
import com.myawesomegames.tazzakhabar.data.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// UI State is correct, but needs Article imported
data class NewsListState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false
)

class NewsListViewModel : ViewModel() {

    private val newsRepository = NewsRepository()
    private val TAG = "NewsListViewModel"

    // Use MutableStateFlow for robust state management
    private val _uiState = MutableStateFlow(NewsListState())
    val uiState: StateFlow<NewsListState> = _uiState.asStateFlow()

    fun loadNews(topic: String, category: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            val articleList = newsRepository.getArticlesForCategory(topic, category)
            Log.d(TAG, "Received ${articleList.size} articles from repository.")

            _uiState.update {
                it.copy(
                    articles = articleList,
                    isLoading = false
                )
            }
        }
    }

    // Function to find an article by its ID from the current list
    fun getArticleById(id: String): Article? {
        return _uiState.value.articles.find { it.id == id }
    }
}