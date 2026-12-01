package com.avanade.carteiradigital.domain.usecase

import com.avanade.carteiradigital.domain.model.Home
import com.avanade.carteiradigital.domain.repository.ContaRepository
import com.avanade.carteiradigital.domain.repository.TransacaoRepository
import com.avanade.carteiradigital.domain.repository.UsuarioRepository

class CarregarHomeUseCase(
    private val usuarioRepository: UsuarioRepository,
    private val contaRepository: ContaRepository,
    private val transacaoRepository: TransacaoRepository
) {

    suspend operator fun invoke(
        usuarioId: String
    ): Home {

        val usuario = usuarioRepository.getUsuarioPorId(
            usuarioId
        ) ?: throw IllegalStateException(
            "Usuário não encontrado"
        )

        val conta = contaRepository.buscarContaPorUsuario(
            usuarioId
        ) ?: throw IllegalStateException(
            "Conta não encontrada"
        )

        val transacoes = transacaoRepository
            .listarTransacoes(conta.id)
            .take(5)

        return Home(
            nomeUsuario = usuario.nome,
            saldo = conta.saldo,
            transacoes = transacoes
        )
    }
}
