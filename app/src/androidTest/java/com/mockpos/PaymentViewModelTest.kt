package com.mockpos

import com.mockpos.viewmodel.PaymentViewModel

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class PaymentViewModelSimpleTest {

    private lateinit var viewModel: PaymentViewModel

    @Before
    fun setup() {
        viewModel = PaymentViewModel()
    }

    @Test
    fun defineValueEmpty() {
        val estado = viewModel.uiState.value
        assertTrue(estado.amount.isEmpty())
        assertTrue(estado.paymentMethod.isEmpty())
    }

    @Test
    fun defineValue() {
        viewModel.setAmount("99.99")
        assertEquals("99.99", viewModel.uiState.value.amount)
    }

    @Test
    fun defineMethod() {
        viewModel.setPaymentMethod("credito")
        assertEquals("credito", viewModel.uiState.value.paymentMethod)
    }

    @Test
    fun clearZeroAll() {
        viewModel.setAmount("50.0")
        viewModel.setPaymentMethod("debito")

        viewModel.clear()

        val estado = viewModel.uiState.value
        assertEquals("", estado.amount)
        assertEquals("", estado.paymentMethod)
    }
}