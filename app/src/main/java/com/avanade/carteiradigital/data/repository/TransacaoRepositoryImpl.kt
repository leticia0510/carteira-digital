package com.avanade.carteiradigital.data.repository

import com.avanade.carteiradigital.data.local.dao.CategoriaDao
import com.avanade.carteiradigital.data.local.dao.TransacaoDao
import com.avanade.carteiradigital.domain.model.HomeTransacao
import com.avanade.carteiradigital.domain.repository.TransacaoRepository

class TransacaoRepositoryImpl(
    private val transacaoDao: TransacaoDao,
    private val categoriaDao: CategoriaDao
) : TransacaoRepository {

    override suspend fun listarTransacoes(
        contaId: String
    ): List<HomeTransacao> {

        val transacoes = transacaoDao.listarTransacoes(contaId)

        return transacoes.map { transacao ->

            val categoria = categoriaDao.buscarCategoria(
                transacao.categoria_id
            )

            HomeTransacao(
                id = transacao.id,
                tipo = transacao.tipo,
                valor = transacao.valor,
                descricao = transacao.descricao,
                dataHora = transacao.data_hora,
                categoriaNome = categoria?.nome
                    ?: transacao.descricao,
                categoriaIcone = categoria?.icone ?: ""
            )
        }
    }
}
