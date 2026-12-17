package com.avanade.carteiradigital.data.mapper

import com.avanade.carteiradigital.data.remote.dto.TransacaoDto
import com.avanade.carteiradigital.domain.model.HomeTransacao
import java.time.Instant

fun TransacaoDto.toDomain(): HomeTransacao {

    return HomeTransacao(
        id = id,
        tipo = if(tipo) "ENTRADA" else "SAÍDA",
        valor = valor,
        descricao = descricao,
        dataHora = Instant.parse(dataHora).toEpochMilli(),
        categoriaNome = categoriaNome,
        categoriaIcone = categoriaIcone
    )
}