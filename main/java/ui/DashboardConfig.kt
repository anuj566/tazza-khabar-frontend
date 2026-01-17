// in file: ui/DashboardConfig.kt

package com.myawesomegames.tazzakhabar.ui

data class Category(val name: String, val key: String)
data class Topic(val name: String, val key: String, val categories: List<Category>)

object DashboardConfig {
    val topics = listOf(
        Topic("Technology", "Technology", listOf(
            Category("AI & Machine Learning", "AI & Machine Learning"),
            Category("Gadgets & Consumer Tech", "Gadgets & Consumer Tech"),
            Category("Cybersecurity & Privacy", "Cybersecurity & Privacy"),
            Category("Startups & Big Tech", "Startups & Big Tech Industry")
        )),
        Topic("Sports", "Sports", listOf(
            Category("Cricket", "Cricket"),
            Category("Football (Soccer)", "Football (Soccer)"),
            Category("Basketball (NBA)", "Basketball (NBA)"),
            Category("Motorsport (F1)", "Motorsport (F1)")
        )),
        Topic("Entertainment", "Entertainment", listOf(
            Category("Movies & TV Shows", "Movies & TV Shows"),
            Category("Celebrities & Pop Culture", "Celebrities & Pop Culture"),
            Category("Music & Concerts", "Music & Concerts"),
            Category("Streaming & OTT", "Streaming & OTT")
        )),
        Topic("Current Affairs", "Current Affairs", listOf(
            Category("Politics & Government", "Politics & Government"),
            Category("Economy & Business", "Economy & Business"),
            Category("Environment & Climate", "Environment & Climate"),
            Category("World News & Geopolitics", "World News & Geopolitics")
        )),
        Topic("Health & Wellness", "Health & Wellness", listOf(
            Category("Medicine & Research", "Medicine & Research"),
            Category("Fitness & Nutrition", "Fitness & Nutrition"),
            Category("Mental Health", "Mental Health"),
            Category("Lifestyle & Longevity", "Lifestyle & Longevity")
        ))
    )
}