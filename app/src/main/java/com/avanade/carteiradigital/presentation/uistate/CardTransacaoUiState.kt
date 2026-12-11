package com.avanade.carteiradigital.presentation.uistate

import com.avanade.carteiradigital.domain.model.TipoTransacao

data class CardTransacaoUiState(
    val id: String,
    val imagem: Int,
    val descricao: String,
    val nome: String,
    val data: String,
    val hora: String,
    val valor: Double,
    val tipo: TipoTransacao
)