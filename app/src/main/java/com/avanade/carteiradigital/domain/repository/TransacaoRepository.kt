package com.avanade.carteiradigital.domain.repository

import com.avanade.carteiradigital.domain.model.HomeTransacao

interface TransacaoRepository {

    suspend fun listarTransacoes(
        contaId: String
    ): List<HomeTransacao>
}
