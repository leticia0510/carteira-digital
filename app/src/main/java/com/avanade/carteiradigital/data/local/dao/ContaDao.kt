package com.avanade.carteiradigital.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.avanade.carteiradigital.data.local.entity.ContaEntity
import com.avanade.carteiradigital.data.local.relation.ContaComTransacoes

@Dao
interface ContaDao {

    @Insert
    suspend fun criarConta(conta: ContaEntity)

    @Query("""
        SELECT * FROM contas
        WHERE usuario_id = :usuarioId
        LIMIT 1
    """)
    suspend fun buscarContaPorUsuario(usuarioId: String): ContaEntity?

    @Query("""
        SELECT * FROM contas
        WHERE id = :contaId
    """)
    suspend fun buscarContaPorId(contaId: String): ContaEntity?

    @Update
    suspend fun atualizarConta(conta: ContaEntity)

    @Transaction
    @Query("""
    SELECT * FROM contas
    WHERE id = :contaId
""")
    suspend fun buscarContaComTransacoes(
        contaId: String
    ): ContaComTransacoes?

}
