package com.editsubscriptiontest.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.editsubscriptiontest.R
import com.editsubscriptiontest.ui.theme.BorderMedium
import com.editsubscriptiontest.ui.theme.Neutral10
import com.editsubscriptiontest.ui.theme.Neutral100
import com.editsubscriptiontest.ui.theme.Neutral30
import com.editsubscriptiontest.ui.theme.Neutral80
import com.editsubscriptiontest.ui.theme.Primary60

data class App(
    val name: String,
    val iconRes: Int,
    val isSelected: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppSelectionBottomSheet(
    isVisible: Boolean,
    onDismiss: () -> Unit,
    onAppSelected: (String,Int) -> Unit,
    selectedApp: String = "Netflix"
) {
    if (isVisible) {
        val apps = remember {
            listOf(
                App("Netflix", R.drawable.ic_netflix, true),
                App("Spotify", R.drawable.ic_spotify),
                App("New York Times", R.drawable.ic_nytimes),
                App("Wall Street Journal", R.drawable.ic_wsj),
                App("Hulu", R.drawable.ic_hulu),
                App("Apple", R.drawable.ic_apple),
                App("Amazon", R.drawable.ic_amazon),
            )
        }
        
        var searchQuery by remember { mutableStateOf("") }
        val filteredApps = remember(searchQuery) {
            if (searchQuery.isEmpty()) {
                apps
            } else {
                apps.filter { it.name.contains(searchQuery, ignoreCase = true) }
            }
        }

        ModalBottomSheet(
            onDismissRequest = onDismiss,
            containerColor = Neutral10,
            contentColor = Neutral100
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 16.dp, 16.dp, 16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "App",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Neutral100,
                        modifier = Modifier.weight(1f),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    
                    TextButton(
                        onClick = onDismiss
                    ) {
                        Text(
                            text = "Done",
                            style = MaterialTheme.typography.labelLarge,
                            color = Primary60
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Search Field
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search", color = Neutral80) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Neutral80
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BorderMedium,
                        unfocusedBorderColor = BorderMedium,
                        focusedTextColor = Neutral100,
                        unfocusedTextColor = Neutral100
                    )
                )
                
                Spacer(modifier = Modifier.height(20.dp))
                
                // Apps List
                LazyColumn(
                    modifier = Modifier.height(300.dp),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    items(filteredApps) { app ->
                        AppItem(
                            app = app,
                            isSelected = app.name == selectedApp,
                            onClick = { onAppSelected(app.name,app.iconRes) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppItem(
    app: App,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(34.dp)
                .clickable { onClick() }
                .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // App Icon
            Image(
                painter = painterResource(id = app.iconRes),
                contentDescription = app.name,
                modifier = Modifier.size(24.dp),
            )

            // App Name
            Text(
                text = app.name,
                style = MaterialTheme.typography.bodyLarge,
                color = Neutral100,
                modifier = Modifier.weight(1f)
            )
            
            // Selection Indicator
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Selected",
                    tint = Primary60,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Divider
        HorizontalDivider(
            modifier = Modifier.padding(vertical = 4.dp),
            thickness = 1.dp,
            color = Neutral30
        )
    }
}
