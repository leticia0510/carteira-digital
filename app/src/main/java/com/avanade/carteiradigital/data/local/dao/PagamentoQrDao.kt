package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.PagamentoQrEntity

@Dao
interface PagamentoQrDao {

    @Insert
    suspend fun criarPagamento(pagamento: PagamentoQrEntity)

    @Query("""
        SELECT * FROM pagamentos_qr
        WHERE transacao_id = :transacaoId
        LIMIT 1
    """)
    suspend fun buscarPorTransacao(
        transacaoId: String
    ): PagamentoQrEntity?
}
