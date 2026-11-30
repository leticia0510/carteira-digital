package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.NotificacaoEntity

@Dao
interface NotificacaoDao {

    @Insert
    suspend fun criarNotificacao(notificacao: NotificacaoEntity)

    @Query("""
        SELECT * FROM notificacoes
        WHERE usuario_id = :usuarioId
        ORDER BY criada_em DESC
    """)
    suspend fun listarNotificacoes(
        usuarioId: String
    ): List<NotificacaoEntity>

    @Query("""
        UPDATE notificacoes
        SET lida = 1
        WHERE id = :id
    """)
    suspend fun marcarComoLida(id: String)

    @Query("""
        SELECT COUNT(*) FROM notificacoes
        WHERE usuario_id = :usuarioId
        AND lida = 0
    """)
    suspend fun contarNaoLidas(usuarioId: String): Int
}
