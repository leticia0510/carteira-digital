package com.avanade.carteiradigital.data.repository

import com.avanade.carteiradigital.data.local.dao.ContaDao
import com.avanade.carteiradigital.data.local.mapper.toDomain
import com.avanade.carteiradigital.data.local.mapper.toEntity
import com.avanade.carteiradigital.domain.model.Conta
import com.avanade.carteiradigital.domain.repository.ContaRepository

class ContaRepositoryImpl(
    private val contaDao: ContaDao
) : ContaRepository {

    override suspend fun criarConta(conta: Conta) {
        contaDao.criarConta(conta.toEntity())
    }

    override suspend fun buscarContaPorUsuario(
        usuarioId: Long
    ): Conta? {
        return contaDao.buscarContaPorUsuario(usuarioId)?.toDomain()
    }
}
