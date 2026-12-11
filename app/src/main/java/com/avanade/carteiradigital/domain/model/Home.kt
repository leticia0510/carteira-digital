package com.avanade.carteiradigital.domain.model

data class Home(
    val nomeUsuario: String,
    val saldo: Double,
    val transacoes: List<HomeTransacao>
)

data class HomeTransacao(
    val id: String,
    val tipo: String,
    val valor: Double,
    val descricao: String,
    val dataHora: Long,
    val categoriaNome: String,
    val categoriaIcone: String
)
