package com.mockpos.data

data class PaymentUiState(
    val amount: String = "",
    val paymentMethod: String = "",
    val isProcessing: Boolean = false,
    val showResult: Boolean = false,
    val isSuccess: Boolean = false,
    val transactionId: String = ""
)