package com.avanade.carteiradigital.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.avanade.carteiradigital.data.local.entity.TransacaoEntity

data class TransacaoComCategoriaDto(
    val id: String,
    val tipo: String,
    val valor: Double,
    val descricao: String,
    val dataHora: Long,
    val categoriaNome: String?,
    val categoriaIcone: String?
)
@Dao
interface TransacaoDao {

    @Insert
    suspend fun criarTransacao(transacao: TransacaoEntity)

    @Query("""
        SELECT * FROM transacoes
        WHERE conta_id = :contaId
        ORDER BY data_hora DESC
    """)
    suspend fun listarTransacoes(contaId: Long): List<TransacaoEntity>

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
        contaId: Long,
        tipo: String
    ): List<TransacaoEntity>

    @Query("""
        SELECT SUM(valor) FROM transacoes
        WHERE conta_id = :contaId
        AND tipo = :tipo
    """)
    suspend fun somarTransacoes(
        contaId: Long,
        tipo: String
    ): Long?

    @Query("""
    SELECT
        t.id AS id,
        t.tipo AS tipo,
        t.valor AS valor,
        t.descricao AS descricao,
        t.data_hora AS dataHora,
        c.nome AS categoriaNome,
        c.icone AS categoriaIcone
    FROM transacoes AS t
    LEFT JOIN categorias AS c
        ON t.categoria_id = c.id
    WHERE t.conta_id = :contaId
""")
    suspend fun listarTransacoesComCategoria(
        contaId: Long
    ): List<TransacaoComCategoriaDto>
}
