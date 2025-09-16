package com.editsubscriptiontest.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.editsubscriptiontest.ui.theme.*
import com.editsubscriptiontest.R
@Composable
fun SubscriptionCard(
    logo:Int,
    appName: String,
    amount: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(90.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Neutral10),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderLight)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Netflix Icon
            Image(
                painter = painterResource(id = logo),
                contentDescription = "Netflix Icon",
                modifier = Modifier.size(48.dp),
            )
            Spacer(modifier = Modifier.width(14.dp))
            
            // App Name and Amount
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = appName,
                    style = MaterialTheme.typography.titleMedium,
                    color = Neutral100,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(2.dp))
                
                Text(
                    text = amount,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Neutral80
                )
            }
        }
    }
}
