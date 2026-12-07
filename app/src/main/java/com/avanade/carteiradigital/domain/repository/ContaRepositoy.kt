package com.avanade.carteiradigital.domain.repository

import com.avanade.carteiradigital.domain.model.Conta

interface ContaRepository {

    suspend fun criarConta(conta: Conta)

    suspend fun buscarContaPorUsuario(
        usuarioId: Long
    ): Conta?
}
