package com.avanade.carteiradigital.domain.model

data class Conta (
    val id: String,
    val usuario_id: String,
    val agencia: String,
    val numero: String,
    val saldo: Long,
    val status: String
)