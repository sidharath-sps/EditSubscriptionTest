package com.editsubscriptiontest.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.editsubscriptiontest.R
import com.editsubscriptiontest.ui.components.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EditSubscriptionUiState(
    val subscriptionLogo : Int = R.drawable.ic_netflix_large,
    val appName: String = "Netflix",
    val amount: String = "$50.00",
    val category: Category = Category("Subscription", R.drawable.ic_subscription),
    val startDate: String = "Apr 12, 2025",
    val frequency: String = "Weekly",
    val remindMe: String = "2 days before",
    val isActive: Boolean = true,
    val isLoading: Boolean = false,
    val showToast: Boolean = false,
    val toastMessage: String = "",
    // Bottom sheet states
    val showAppBottomSheet: Boolean = false,
    val showAmountBottomSheet: Boolean = false,
    val showCategoryBottomSheet: Boolean = false,
    val showFrequencyBottomSheet: Boolean = false,
    val showDatePicker: Boolean = false
)

class EditSubscriptionViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(EditSubscriptionUiState())
    val uiState: StateFlow<EditSubscriptionUiState> = _uiState.asStateFlow()

    fun updateAppName(appName: String) {
        _uiState.value = _uiState.value.copy(appName = appName)
    }
    fun updateAppLogo(appLogo: Int) {
        _uiState.value = _uiState.value.copy(subscriptionLogo = appLogo)
    }

    fun updateAmount(amount: String) {
        _uiState.value = _uiState.value.copy(amount = amount)
    }

    fun updateCategory(category: Category) {
        _uiState.value = _uiState.value.copy(category = category)
    }

    fun updateStartDate(startDate: String) {
        _uiState.value = _uiState.value.copy(startDate = startDate)
    }

    fun updateFrequency(frequency: String) {
        _uiState.value = _uiState.value.copy(frequency = frequency)
    }

    fun updateRemindMe(remindMe: String) {
        _uiState.value = _uiState.value.copy(remindMe = remindMe)
    }

    fun toggleActive() {
        _uiState.value = _uiState.value.copy(isActive = !_uiState.value.isActive)
    }

    fun saveSubscription() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            // Simulate API call
            kotlinx.coroutines.delay(2000)
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                showToast = true,
                toastMessage = "Subscription saved successfully!"
            )
        }
    }

    fun deleteSubscription() {
        _uiState.value = _uiState.value.copy(
            showToast = true,
            toastMessage = "Subscription deleted successfully!"
        )
    }

    fun dismissToast() {
        _uiState.value = _uiState.value.copy(showToast = false, toastMessage = "")
    }

    // Bottom sheet functions
    fun showAppBottomSheet() {
        _uiState.value = _uiState.value.copy(showAppBottomSheet = true)
    }

    fun dismissAppBottomSheet() {
        _uiState.value = _uiState.value.copy(showAppBottomSheet = false)
    }

    fun showAmountBottomSheet() {
        _uiState.value = _uiState.value.copy(showAmountBottomSheet = true)
    }

    fun dismissAmountBottomSheet() {
        _uiState.value = _uiState.value.copy(showAmountBottomSheet = false)
    }

    fun showCategoryBottomSheet() {
        _uiState.value = _uiState.value.copy(showCategoryBottomSheet = true)
    }

    fun dismissCategoryBottomSheet() {
        _uiState.value = _uiState.value.copy(showCategoryBottomSheet = false)
    }

    fun showFrequencyBottomSheet() {
        _uiState.value = _uiState.value.copy(showFrequencyBottomSheet = true)
    }

    fun dismissFrequencyBottomSheet() {
        _uiState.value = _uiState.value.copy(showFrequencyBottomSheet = false)
    }

    fun showDatePicker() {
        _uiState.value = _uiState.value.copy(showDatePicker = true)
    }

    fun dismissDatePicker() {
        _uiState.value = _uiState.value.copy(showDatePicker = false)
    }
}
