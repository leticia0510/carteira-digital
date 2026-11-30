package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.AgendamentoEntity

@Dao
interface AgendamentoDao {

    @Insert
    suspend fun criarAgendamento(agendamento: AgendamentoEntity)

    @Query("""
        SELECT * FROM agendamentos
        WHERE conta_id = :contaId
        ORDER BY data_execucao ASC
    """)
    suspend fun listarAgendamentos(
        contaId: String
    ): List<AgendamentoEntity>

    @Query("""
        UPDATE agendamentos
        SET status = :status
        WHERE id = :id
    """)
    suspend fun atualizarStatus(
        id: String,
        status: String
    )

    @Delete
    suspend fun excluirAgendamento(agendamento: AgendamentoEntity)
}
