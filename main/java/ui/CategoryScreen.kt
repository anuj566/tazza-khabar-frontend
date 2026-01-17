// in file: ui/CategoryScreen.kt

package com.myawesomegames.tazzakhabar.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CategoryScreen(
    topicKey: String,
    // Add the NavController parameter here
    navController: NavController
) {
    val topic = DashboardConfig.topics.find { it.key == topicKey } ?: return
    val pagerState = rememberPagerState(pageCount = { topic.categories.size })
    val coroutineScope = rememberCoroutineScope()

    Column {
        TabRow(selectedTabIndex = pagerState.currentPage) {
            topic.categories.forEachIndexed { index, category ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    text = { Text(category.name) }
                )
            }
        }
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            key = { pageIndex -> topic.categories[pageIndex].key }
        ) { pageIndex ->
            val category = topic.categories[pageIndex]
            NewsListScreen(
                topic = topic.key,
                category = category.key,
                navController = navController
            )
        }
    }
}