package com.avanade.carteiradigital.presentation.uistate

data class HomeUiState(

    val nomeUsuario: String = "",
    val saldo: Double = 0.0,
    val saldoVisivel: Boolean = true,
    val transacoes: List<CardTransacaoUiState> = emptyList(),
    val isLoading: Boolean = false,
    val erro: String? = null

)

data class HomeTransacaoUiState(

    val image: Int,
    val description: String,
    val name: String,
    val date: String,
    val hour: String,
    val value: Double,
    val tipo: String

)
