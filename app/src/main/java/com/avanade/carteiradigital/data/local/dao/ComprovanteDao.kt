package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.ComprovanteEntity

@Dao
interface ComprovanteDao {

    @Insert
    suspend fun criarComprovante(comprovante: ComprovanteEntity)

    @Query("""
        SELECT * FROM comprovantes
        WHERE transacao_id = :transacaoId
        LIMIT 1
    """)
    suspend fun buscarPorTransacao(
        transacaoId: String
    ): ComprovanteEntity?
}
