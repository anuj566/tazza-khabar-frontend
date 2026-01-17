// in file: data/NewsRepository.kt

package com.myawesomegames.tazzakhabar.data

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.myawesomegames.tazzakhabar.ui.Article
import kotlinx.coroutines.tasks.await

class NewsRepository {
    private val db = FirebaseFirestore.getInstance()
    private val TAG = "NewsRepository"

    suspend fun getArticlesForCategory(topic: String, category: String): List<Article> {
        Log.d(TAG, "Fetching articles for Topic: $topic, Category: $category")

        return try {
            val snapshot = db.collection("articles")
                .whereEqualTo("topic", topic)
                .whereEqualTo("category", category)
                .orderBy("published_timestamp", Query.Direction.DESCENDING)
                .limit(10)
                .get()
                .await()

            val articles = snapshot.documents.mapNotNull { document ->
                val article = document.toObject(Article::class.java)
                article?.copy(id = document.id)
            }

            Log.d(TAG, "Firestore returned ${articles.size} articles.")
            articles
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching articles from Firestore", e)
            emptyList()
        }
    }
}