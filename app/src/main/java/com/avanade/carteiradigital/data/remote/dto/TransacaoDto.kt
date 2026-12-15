package com.avanade.carteiradigital.data.remote.dto

data class TransacaoDto(
    val id: String,
    val contaId: Long,
    val tipo: Boolean,
    val valor: Double,
    val descricao: String,
    val categoriaNome: String,
    val categoriaIcone: String,
    val dataHora: String
)