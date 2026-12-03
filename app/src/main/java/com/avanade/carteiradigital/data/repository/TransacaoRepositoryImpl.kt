package com.avanade.carteiradigital.data.repository

import com.avanade.carteiradigital.data.local.dao.TransacaoDao
import com.avanade.carteiradigital.data.mapper.toDomain
import com.avanade.carteiradigital.domain.model.HomeTransacao
import com.avanade.carteiradigital.domain.repository.TransacaoRepository

class TransacaoRepositoryImpl(
    private val transacaoDao: TransacaoDao
) : TransacaoRepository {

    override suspend fun listarTransacoes(
        contaId: String
    ): List<HomeTransacao> {

        return transacaoDao
            .listarTransacoesComCategoria(contaId)
            .map { it.toDomain() }
    }
}