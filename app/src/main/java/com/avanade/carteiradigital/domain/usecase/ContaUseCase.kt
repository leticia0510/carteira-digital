package com.avanade.carteiradigital.domain.usecase

import com.avanade.carteiradigital.domain.model.Conta
import com.avanade.carteiradigital.domain.repository.ContaRepository
import java.util.UUID

class ContaUseCase(
    private val contaRepository: ContaRepository
) {
    suspend operator fun invoke(
        usuarioId: Long,
        agencia: String,
        numero: String,
        saldo: Double,
        status: String
    ) {

        val conta = Conta(
            usuarioId = usuarioId,
            agencia = agencia,
            numero = numero,
            saldo = saldo,
            status = status
        )

        contaRepository.criarConta(conta)
    }
}