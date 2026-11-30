
package com.avanade.carteiradigital.domain.usecase

import com.avanade.carteiradigital.domain.model.Usuario
import com.avanade.carteiradigital.domain.repository.UsuarioRepository
import java.util.UUID

class CadastroUseCase(
    private val repository: UsuarioRepository
) {

    suspend operator fun invoke(
        nome: String,
        email: String,
        senhaHash: String
    ) {
        val usuario = Usuario(
            id = UUID.randomUUID().toString(),
            nome = nome,
            email = email,
            senhaHash = senhaHash
        )

        repository.criarUsuario(usuario)
    }
}
