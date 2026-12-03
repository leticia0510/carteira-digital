package com.avanade.carteiradigital.domain.repository

import com.avanade.carteiradigital.domain.model.Conta

interface ContaRepository {

    suspend fun buscarContaPorUsuario(
        usuarioId: String
    ): Conta?
}
