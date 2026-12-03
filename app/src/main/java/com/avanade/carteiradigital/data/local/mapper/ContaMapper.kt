package com.avanade.carteiradigital.data.local.mapper

import com.avanade.carteiradigital.data.local.entity.ContaEntity
import com.avanade.carteiradigital.domain.model.Conta

fun ContaEntity.toDomain(): Conta {
    return Conta(
        id = id,
        usuario_id = usuario_id,
        agencia = agencia,
        numero = numero,
        saldo = saldo,
        status = status
    )
}