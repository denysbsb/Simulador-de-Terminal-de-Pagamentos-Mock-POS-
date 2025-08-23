package com.mockpos.ui

import com.mockpos.viewmodel.PaymentViewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.mockpos.data.PaymentUiState
import com.mockpos.BuildConfig
import com.mockpos.R
import com.mockpos.ui.theme.PaymentTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentScreen(viewModel: PaymentViewModel = viewModel()) {
    val state by viewModel.uiState

    PaymentTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(BuildConfig.TITULO) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colorResource(R.color.principal),
                        titleContentColor = Color.White
                    )
                )
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding)) {
                when {
                    state.isProcessing -> ProcessingScreen()
                    state.showResult -> PaymentDialog(state, viewModel::clear)
                    else -> PaymentForm(
                        state = state,
                        onAmountChange = viewModel::setAmount,
                        onMethodSelected = viewModel::setPaymentMethod,
                        onProcessPayment = viewModel::processPayment
                    )
                }
            }
        }
    }
}

@Composable
fun PaymentForm(
    state: PaymentUiState,
    onAmountChange: (String) -> Unit,
    onMethodSelected: (String) -> Unit,
    onProcessPayment: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            stringResource(R.string.enter_purchase_value),
            fontWeight = FontWeight.Bold
        )
        OutlinedTextField(
            value = state.amount,
            onValueChange = { if (it.matches(Regex("^\\d*(\\.\\d{0,2})?$"))) onAmountChange(it) },
            label = { Text(stringResource(R.string.value_placeholder)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            listOf(stringResource(R.string.credit), stringResource(R.string.debit)).forEach { method ->
                val isSelected = state.paymentMethod == method
                Button(
                    onClick = { onMethodSelected(method) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) colorResource(R.color.principal) else Color.LightGray
                    )
                ) {
                    Text(method)
                }
            }
        }

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = onProcessPayment,
            enabled = state.amount.isNotBlank() && state.paymentMethod.isNotEmpty(),
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (state.amount.isNotBlank() && state.paymentMethod.isNotEmpty()) colorResource(R.color.principal) else Color.LightGray
            )
        ) {
            Text(stringResource(R.string.make_payment))
        }
    }
}

@Composable
fun ProcessingScreen() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(color = colorResource(R.color.principal))
        Spacer(Modifier.height(16.dp))
        Text(stringResource(R.string.processing))
    }
}

