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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.editsubscriptiontest.R
import com.editsubscriptiontest.ui.theme.Neutral10
import com.editsubscriptiontest.ui.theme.Neutral100
import com.editsubscriptiontest.ui.theme.Neutral30
import com.editsubscriptiontest.ui.theme.Primary60

data class Category(
    val name: String,
    val icon: Int,
    val isSelected: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategorySelectionBottomSheet(
    isVisible: Boolean,
    onDismiss: () -> Unit,
    onCategorySelected: (Category) -> Unit,
    selectedCategory: Category = Category("Subsciption", R.drawable.ic_subscription)
) {
    if (isVisible) {
        val categories = remember {
            listOf(
                Category("Subscription", R.drawable.ic_subscription, true),
                Category("Utility", R.drawable.ic_utility),
                Category("Card Payment", R.drawable.ic_card_payment),
                Category("Loan", R.drawable.ic_loan),
                Category("Rent", R.drawable.ic_rent)
            )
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
                        text = "Category",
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

                // Categories List
                LazyColumn(
                    modifier = Modifier.height(200.dp),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    items(categories) { category ->
                        CategoryItem(
                            category = category,
                            isSelected = category.name == selectedCategory.name,
                            onClick = { onCategorySelected(category) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryItem(
    category: Category,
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
            // Category Icon

                Image(
                    painter = painterResource(id = category.icon),
                    contentDescription = category.name,
                    modifier = Modifier.size(20.dp)
                )


            // Category Name
            Text(
                text = category.name,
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
        if (category.name != "Rent") {
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 4.dp),
                thickness = 1.dp,
                color = Neutral30
            )
        }
    }
}
