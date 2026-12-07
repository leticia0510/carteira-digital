package com.avanade.carteiradigital.data.mapper

import com.avanade.carteiradigital.data.local.dao.TransacaoComCategoriaDto
import com.avanade.carteiradigital.domain.model.HomeTransacao

fun TransacaoComCategoriaDto.toDomain(): HomeTransacao {
    return HomeTransacao(
        id = id,
        tipo = tipo,
        valor = valor,
        descricao = descricao,
        dataHora = data_hora,
        categoriaNome = categoriaNome ?: descricao,
        categoriaIcone = categoriaIcone ?: ""
    )
}