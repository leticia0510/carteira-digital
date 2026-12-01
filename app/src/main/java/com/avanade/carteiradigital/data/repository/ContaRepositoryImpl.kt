
package com.avanade.carteiradigital.data.repository

import com.avanade.carteiradigital.data.local.dao.ContaDao
import com.avanade.carteiradigital.data.local.entity.ContaEntity
import com.avanade.carteiradigital.domain.repository.ContaRepository

class ContaRepositoryImpl(
    private val contaDao: ContaDao
) : ContaRepository {

    override suspend fun buscarContaPorUsuario(
        usuarioId: String
    ): ContaEntity? {

        return contaDao.buscarContaPorUsuario(usuarioId)
    }
}
