package com.avanade.carteiradigital.data.repository

import com.avanade.carteiradigital.data.mapper.toDomain
import com.avanade.carteiradigital.data.remote.api.TransacaoApi
import com.avanade.carteiradigital.domain.model.HomeTransacao
import com.avanade.carteiradigital.domain.repository.TransacaoRepository

class TransacaoRepositoryImpl(
    private val transacaoApi: TransacaoApi
) : TransacaoRepository {

    override suspend fun listarTransacoes(
        contaId: Long
    ): List<HomeTransacao> {

        return transacaoApi
            .listarTransacoes(contaId)
            .map { it.toDomain() }
            .sortedByDescending { it.dataHora }
    }
}