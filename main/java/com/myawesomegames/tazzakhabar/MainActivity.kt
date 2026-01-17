// in file: MainActivity.kt

package com.myawesomegames.tazzakhabar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.myawesomegames.tazzakhabar.data.ArticleHolder
import com.myawesomegames.tazzakhabar.ui.*
import com.myawesomegames.tazzakhabar.ui.theme.TazzaKhabarTheme
import kotlinx.coroutines.launch
import java.lang.Thread.sleep

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // This line handles the splash screen logic
        installSplashScreen()

        // This line forces the splash screen to be visible for 2 seconds for testing
        sleep(2000)

        setContent {
            TazzaKhabarTheme {
                TazzaKhabarApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TazzaKhabarApp() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navController = rememberNavController()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            AppDrawer(
                navController = navController,
                closeDrawer = { scope.launch { drawerState.close() } }
            )
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Tazza Khabar") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = "category_screen/${DashboardConfig.topics.first().key}",
                modifier = Modifier.padding(paddingValues)
            ) {
                composable(
                    route = "category_screen/{topicKey}",
                    arguments = listOf(navArgument("topicKey") { type = NavType.StringType })
                ) { backStackEntry ->
                    val topicKey = backStackEntry.arguments?.getString("topicKey") ?: DashboardConfig.topics.first().key
                    CategoryScreen(
                        topicKey = topicKey,
                        navController = navController
                    )
                }

                composable(route = "news_detail") {
                    val article = ArticleHolder.article
                    if (article != null) {
                        NewsDetailScreen(
                            title = article.title,
                            summary = article.summary,
                            articleUrl = article.link
                        )
                    } else {
                        Text("Article not found. Please go back.")
                    }
                }
            }
        }
    }
}