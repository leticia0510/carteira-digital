package com.avanade.carteiradigital.domain.repository

import com.avanade.carteiradigital.data.local.entity.ContaEntity

interface ContaRepository {

    suspend fun buscarContaPorUsuario(
        usuarioId: String
    ): ContaEntity?
}
