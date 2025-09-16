package com.editsubscriptiontest.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.editsubscriptiontest.R
import com.editsubscriptiontest.ui.components.AmountInputBottomSheet
import com.editsubscriptiontest.ui.components.AppSelectionBottomSheet
import com.editsubscriptiontest.ui.components.CategorySelectionBottomSheet
import com.editsubscriptiontest.ui.components.DeleteButton
import com.editsubscriptiontest.ui.components.FrequencySelectionBottomSheet
import com.editsubscriptiontest.ui.components.SubscriptionCard
import com.editsubscriptiontest.ui.components.SubscriptionFormCard
import com.editsubscriptiontest.ui.theme.Neutral
import com.editsubscriptiontest.ui.theme.Neutral100
import com.editsubscriptiontest.ui.theme.Primary60
import com.editsubscriptiontest.ui.viewmodel.EditSubscriptionViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditSubscriptionScreen(
    modifier: Modifier = Modifier,
    viewModel: EditSubscriptionViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Neutral)
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        EditSubscriptionHeader(
            onSaveClick = viewModel::saveSubscription,
            isLoading = uiState.isLoading
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Subscription Card
        SubscriptionCard(
            logo = uiState.subscriptionLogo,
            appName = uiState.appName,
            amount = uiState.amount
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Form Fields
        SubscriptionFormCard(
            uiState = uiState,
            onRemindMeChange = viewModel::updateRemindMe,
            onToggleActive = viewModel::toggleActive,
            onAppClick = viewModel::showAppBottomSheet,
            onAmountClick = viewModel::showAmountBottomSheet,
            onCategoryClick = viewModel::showCategoryBottomSheet,
            onStartDateClick = viewModel::showDatePicker,
            onFrequencyClick = viewModel::showFrequencyBottomSheet
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Delete Button
        DeleteButton(
            onClick = viewModel::deleteSubscription
        )
    }

    // Bottom Sheets
    AppSelectionBottomSheet(
        isVisible = uiState.showAppBottomSheet,
        onDismiss = viewModel::dismissAppBottomSheet,
        onAppSelected = { appName, appIcon ->
            viewModel.updateAppName(appName)
            viewModel.updateAppLogo(appIcon)
            viewModel.dismissAppBottomSheet()
        },
        selectedApp = uiState.appName
    )

    AmountInputBottomSheet(
        isVisible = uiState.showAmountBottomSheet,
        onDismiss = viewModel::dismissAmountBottomSheet,
        onAmountChanged = { amount ->
            viewModel.updateAmount("$$amount")
        },
        currentAmount = uiState.amount
    )

    CategorySelectionBottomSheet(
        isVisible = uiState.showCategoryBottomSheet,
        onDismiss = viewModel::dismissCategoryBottomSheet,
        onCategorySelected = { category ->
            viewModel.updateCategory(category)
            viewModel.dismissCategoryBottomSheet()
        },
        selectedCategory = uiState.category
    )

    FrequencySelectionBottomSheet(
        isVisible = uiState.showFrequencyBottomSheet,
        onDismiss = viewModel::dismissFrequencyBottomSheet,
        onFrequencySelected = { frequency ->
            viewModel.updateFrequency(frequency)
            viewModel.dismissFrequencyBottomSheet()
        },
        selectedFrequency = uiState.frequency
    )

    // Date Picker
    if (uiState.showDatePicker) {
        val context = LocalContext.current
        val datePicker = remember { android.app.DatePickerDialog(context) }

        LaunchedEffect(uiState.showDatePicker) {
            datePicker.setOnDateSetListener { _, year, month, dayOfMonth ->
                val calendar = Calendar.getInstance()
                calendar.set(year, month, dayOfMonth)
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                val formattedDate = dateFormat.format(calendar.time)
                viewModel.updateStartDate(formattedDate)
                viewModel.dismissDatePicker()
            }
            datePicker.show()
        }
    }
}

@Composable
private fun EditSubscriptionHeader(
    onSaveClick: () -> Unit,
    isLoading: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Back Button
        Image(
            painter = painterResource(id = R.drawable.ic_button),
            contentDescription = "Back",
            modifier = Modifier.size(32.dp)
        )


        // Title
        Text(
            text = "Edit Subscription",
            style = MaterialTheme.typography.headlineMedium,
            color = Neutral100,
            modifier = Modifier.weight(1f),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        // Save Button
        TextButton(
            onClick = onSaveClick,
            enabled = !isLoading
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    color = Primary60,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Save",
                    style = MaterialTheme.typography.labelLarge,
                    color = Primary60
                )
            }
        }
    }
}
