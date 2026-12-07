
package com.avanade.carteiradigital.data.repository

import com.avanade.carteiradigital.data.local.dao.ContaDao
import com.avanade.carteiradigital.data.local.dao.UsuarioDao
import com.avanade.carteiradigital.data.local.entity.ContaEntity
import com.avanade.carteiradigital.data.local.entity.UsuarioEntity
import com.avanade.carteiradigital.data.local.mapper.toDomain
import com.avanade.carteiradigital.data.local.mapper.toEntity
import com.avanade.carteiradigital.domain.model.Usuario
import com.avanade.carteiradigital.domain.repository.UsuarioRepository

class UsuarioRepositoryImpl(
    private val usuarioDao: UsuarioDao,
    private val contaDao: ContaDao
) : UsuarioRepository {

    override suspend fun criarUsuario(usuario: Usuario) {
        val id = usuarioDao.criarUsuario(usuario.toEntity())
        contaDao.criarConta(
            ContaEntity(
                usuarioId = id,
                agencia = "0001"
            )
        )
    }

    override suspend fun buscarUsuarioPorEmail(email: String): Usuario? {
        return usuarioDao.buscarUsuarioPorEmail(email)?.toDomain()
    }

    override suspend fun login(email: String, senha: String): Usuario? {
        return usuarioDao.login(email, senha)?.toDomain()
    }

    override suspend fun getUsuarioPorId(id: Long): Usuario? {
        return usuarioDao.getUsuarioPorId(id)?.toDomain()
    }
}
