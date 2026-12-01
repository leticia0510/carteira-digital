
package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.TransferenciaEntity

@Dao
interface TransferenciaDao {

    @Insert
    suspend fun criarTransferencia(transferencia: TransferenciaEntity)

    @Query("""
        SELECT * FROM transferencias
        WHERE transacao_id = :transacaoId
        LIMIT 1
    """)
    suspend fun buscarPorTransacao(
        transacaoId: String
    ): TransferenciaEntity?

    @Query("""
        UPDATE transferencias
        SET status = :status
        WHERE id = :id
    """)
    suspend fun atualizarStatus(
        id: String,
        status: String
    )
}
