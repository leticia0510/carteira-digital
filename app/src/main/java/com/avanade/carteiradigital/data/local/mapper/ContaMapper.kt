package com.avanade.carteiradigital.data.local.mapper

import com.avanade.carteiradigital.data.local.entity.ContaEntity
import com.avanade.carteiradigital.domain.model.Conta

fun ContaEntity.toDomain(): Conta {
    return Conta(
        id = id,
        usuarioId = usuarioId,
        agencia = agencia,
        numero = numero,
        saldo = saldo,
        status = status
    )
}

fun Conta.toEntity(): ContaEntity {
    return ContaEntity(
        id = id,
        usuarioId = usuarioId,
        agencia = agencia,
        numero = numero,
        saldo = saldo,
        status = status
    )
}