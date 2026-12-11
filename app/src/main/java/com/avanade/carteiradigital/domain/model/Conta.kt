package com.avanade.carteiradigital.domain.model

data class Conta (
    val id: Long = 0L,
    val usuarioId: Long,
    val agencia: String,
    val numero: String,
    val saldo: Double,
    val status: String
)