package com.editsubscriptiontest

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.editsubscriptiontest.ui.theme.EditSubscriptionTestTheme
import com.editsubscriptiontest.ui.screens.EditSubscriptionScreen
import com.editsubscriptiontest.ui.viewmodel.EditSubscriptionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EditSubscriptionTestTheme {
                val viewModel: EditSubscriptionViewModel = viewModel()
                val context = LocalContext.current
                val uiState = viewModel.uiState.collectAsStateWithLifecycle()
                
                // Show toast when needed
                LaunchedEffect(uiState.value.showToast) {
                    if (uiState.value.showToast) {
                        Toast.makeText(context, uiState.value.toastMessage, Toast.LENGTH_SHORT).show()
                        viewModel.dismissToast()
                    }
                }
                
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EditSubscriptionScreen(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}
