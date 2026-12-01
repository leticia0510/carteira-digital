package com.avanade.carteiradigital.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.avanade.carteiradigital.data.local.entity.TransacaoEntity

@Dao
interface TransacaoDao {

    @Insert
    suspend fun criarTransacao(transacao: TransacaoEntity)

    @Query("""
        SELECT * FROM transacoes
        WHERE conta_id = :contaId
        ORDER BY data_hora DESC
    """)
    suspend fun listarTransacoes(contaId: String): List<TransacaoEntity>

    @Query("""
        SELECT * FROM transacoes
        WHERE id = :transacaoId
        LIMIT 1
    """)
    suspend fun buscarTransacao(transacaoId: String): TransacaoEntity?

    @Query("""
        SELECT * FROM transacoes
        WHERE conta_id = :contaId
        AND tipo = :tipo
        ORDER BY data_hora DESC
    """)
    suspend fun listarPorTipo(
        contaId: String,
        tipo: String
    ): List<TransacaoEntity>

    @Query("""
        SELECT SUM(valor) FROM transacoes
        WHERE conta_id = :contaId
        AND tipo = :tipo
    """)
    suspend fun somarTransacoes(
        contaId: String,
        tipo: String
    ): Long?
}
