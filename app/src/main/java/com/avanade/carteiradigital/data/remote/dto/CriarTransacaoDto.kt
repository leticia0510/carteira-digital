package com.avanade.carteiradigital.data.remote.dto

data class CriarTransacaoDto(
    val contaId: Long,
    val tipo: String,
    val valor: Double,
    val descricao: String,
    val categoriaNome: String,
    val categoriaIcone: String,
    val dataHora: String
)