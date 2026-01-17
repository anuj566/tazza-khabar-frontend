// in file: data/Article.kt

package com.myawesomegames.tazzakhabar.ui

import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Article(
    val id: String = "",
    val title: String = "",
    val link: String = "",
    val summary: String = "",
    val topic: String = "",
    val category: String = "",
    val source_domain: String = "",
    // This tells Firestore to automatically convert its timestamp into a Date object
    @ServerTimestamp val published_timestamp: Date? = null,
    val image_url: String = ""
)