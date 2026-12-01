
package com.avanade.carteiradigital.domain.model

data class Home(
    val nomeUsuario: String,
    val saldo: Long,
    val transacoes: List<HomeTransacao>
)

data class HomeTransacao(
    val id: String,
    val tipo: String,
    val valor: Long,
    val descricao: String,
    val dataHora: Long,
    val categoriaNome: String,
    val categoriaIcone: String
)
