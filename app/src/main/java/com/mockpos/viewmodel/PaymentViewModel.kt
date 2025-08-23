package com.mockpos.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random
import androidx.compose.runtime.State
import com.mockpos.data.PaymentUiState

class PaymentViewModel : ViewModel() {
    private val _uiState = mutableStateOf(PaymentUiState())
    val uiState: State<PaymentUiState> = _uiState

    fun setAmount(value: String) {
        _uiState.value = _uiState.value.copy(amount = value)
    }

    fun setPaymentMethod(method: String) {
        _uiState.value = _uiState.value.copy(paymentMethod = method)
    }

    fun processPayment() {
        val amount = _uiState.value.amount.toDoubleOrNull() ?: return
        val method = _uiState.value.paymentMethod

        if (amount <= 0 || method.isEmpty()) return

        _uiState.value = _uiState.value.copy(isProcessing = true)

        viewModelScope.launch {
            delay(2000)

            val isSuccess = Random.nextDouble() < 0.8
            _uiState.value = _uiState.value.copy(
                isProcessing = false,
                showResult = true,
                isSuccess = isSuccess,
                transactionId = "T${System.currentTimeMillis().toString().takeLast(6)}"
            )
        }
    }

    fun clear() {
        _uiState.value = PaymentUiState()
    }
}

