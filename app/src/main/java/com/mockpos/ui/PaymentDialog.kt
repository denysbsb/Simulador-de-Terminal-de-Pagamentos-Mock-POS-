package com.mockpos.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import com.mockpos.R
import com.mockpos.data.PaymentUiState

@Composable
fun PaymentDialog(state: PaymentUiState, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (state.isSuccess) stringResource(R.string.approve) else stringResource(R.string.refuse))
        },
        text = {
            Column {
                Text(stringResource(R.string.id, state.transactionId))
                Text(stringResource(R.string.method, state.paymentMethod))
                Text(stringResource(R.string.value, state.amount))
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.principal))
            ) {
                Text(stringResource(R.string.close_sale))
            }
        }
    )
}