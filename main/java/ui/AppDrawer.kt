// in file: ui/AppDrawer.kt

package com.myawesomegames.tazzakhabar.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun AppDrawer(navController: NavController, closeDrawer: () -> Unit) {
    val topics = DashboardConfig.topics
    val configuration = LocalConfiguration.current
    val drawerWidth = configuration.screenWidthDp.dp * 0.75f

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(drawerWidth)
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Text(
            text = "Tazza Khabar",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp),
            // Add the correct color
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(topics) { topic ->
                Text(
                    text = topic.name,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("category_screen/${topic.key}") {
                                popUpTo(navController.graph.startDestinationId)
                                launchSingleTop = true
                            }
                            closeDrawer()
                        }
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    // Add the correct color
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}