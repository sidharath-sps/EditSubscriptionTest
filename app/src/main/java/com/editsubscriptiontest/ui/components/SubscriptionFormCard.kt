package com.editsubscriptiontest.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.editsubscriptiontest.R
import com.editsubscriptiontest.ui.theme.BorderLight
import com.editsubscriptiontest.ui.theme.Neutral10
import com.editsubscriptiontest.ui.theme.Neutral100
import com.editsubscriptiontest.ui.theme.Neutral20
import com.editsubscriptiontest.ui.theme.Neutral30
import com.editsubscriptiontest.ui.theme.Neutral80
import com.editsubscriptiontest.ui.theme.SuccessGreen
import com.editsubscriptiontest.ui.viewmodel.EditSubscriptionUiState

@Composable
fun SubscriptionFormCard(
    uiState: EditSubscriptionUiState,
    onRemindMeChange: (String) -> Unit,
    onToggleActive: () -> Unit,
    onAppClick: () -> Unit,
    onAmountClick: () -> Unit,
    onCategoryClick: () -> Unit,
    onStartDateClick: () -> Unit,
    onFrequencyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // First Form Card - App, Amount, Category
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Neutral10),
            border = androidx.compose.foundation.BorderStroke(1.dp, BorderLight)
        ) {
            Column(
                modifier = Modifier.padding(12.dp, 18.dp)
            ) {
                // App Field
                ClickableFormFieldRow(
                    label = "App",
                    value = uiState.appName,

                    showDropdown = true,
                    onClick = onAppClick
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = Neutral30
                )
                
                // Amount Field
                ClickableFormFieldRow(
                    label = "Amount",
                    value = uiState.amount,
                    showDropdown = false,
                    onClick = onAmountClick
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = Neutral30
                )
                
                // Category Field
                ClickableCategoryFieldRow(
                    label = "Category",
                    value = uiState.category,
                    onClick = onCategoryClick
                )
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        // Second Form Card - Start Date, Frequency, Remind Me, Active
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Neutral10),
            border = androidx.compose.foundation.BorderStroke(1.dp, BorderLight)
        ) {
            Column(
                modifier = Modifier.padding(12.dp, 18.dp)
            ) {
                // Start Date Field
                ClickableStartDateFieldRow(
                    label = "Start Date",
                    value = uiState.startDate,
                    onClick = onStartDateClick
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = Neutral30
                )
                
                // Frequency Field
                ClickableFormFieldRow(
                    label = "Frequency",
                    value = uiState.frequency,
                    showDropdown = true,
                    onClick = onFrequencyClick
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = Neutral30
                )
                
                // Remind Me Field
                FormFieldRow(
                    label = "Remind Me",
                    value = uiState.remindMe,
                    showDropdown = true
                )

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = Neutral30
                )
                
                // Active Toggle
                ActiveToggleRow(
                    label = "Active",
                    isActive = uiState.isActive,
                    onToggle = onToggleActive
                )
            }
        }
    }
}

@Composable
private fun FormFieldRow(
    label: String,
    value: String,
    showDropdown: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(34.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = Neutral80,
            modifier = Modifier.weight(1f)
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = Neutral100
            )
            
            if (showDropdown) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_dropdown_arrow),
                    contentDescription = "Dropdown",
                    tint = Neutral80,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun ActiveToggleRow(
    label: String,
    isActive: Boolean,
    onToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(34.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = Neutral80,
            modifier = Modifier.weight(1f)
        )
        
        // Custom Toggle Switch
        Box(
            modifier = Modifier
                .width(49.dp)
                .height(30.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(if (isActive) SuccessGreen else Neutral30)
                .clickable { onToggle() }
        ) {
            val animatedOffset by animateFloatAsState(
                targetValue = if (isActive) 19f else 4f,
                animationSpec = tween(durationMillis = 200),
                label = "toggle_offset"
            )
            
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .offset(x = animatedOffset.dp, y = 2.dp)
                    .clip(CircleShape)
                    .background(Neutral10)
                    .padding(2.dp)
            )
        }
    }
}

@Composable
private fun ClickableFormFieldRow(
    label: String,
    value: String,
    showDropdown: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(34.dp)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = Neutral80,
            modifier = Modifier.weight(1f)
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = Neutral100
            )
            
            if (showDropdown) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_dropdown_arrow),
                    contentDescription = "Dropdown",
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun ClickableCategoryFieldRow(
    label: String,
    value: Category,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(34.dp)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = Neutral80,
            modifier = Modifier.weight(1f)
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Image(
                painter = painterResource(id = value.icon),
                contentDescription = "Dropdown",
                modifier = Modifier.size(18.dp)
            )
            
            Text(
                text = value.name,
                style = MaterialTheme.typography.bodyLarge,
                color = Neutral100
            )

            Icon(
                painter = painterResource(id = R.drawable.ic_dropdown_arrow),
                contentDescription = "Dropdown",
                tint = Neutral80,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun ClickableStartDateFieldRow(
    label: String,
    value: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(34.dp)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = Neutral80,
            modifier = Modifier.weight(1f)
        )
        
        Box(
            modifier = Modifier
                .height(34.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Neutral20)
                .padding(horizontal = 8.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                color = Neutral100
            )
        }
    }
}
