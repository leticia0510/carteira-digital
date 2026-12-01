package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.TokenRecuperacaoEntity

@Dao
interface TokenRecuperacaoDao {

    @Insert
    suspend fun criarToken(token: TokenRecuperacaoEntity)

    @Query("""
        SELECT * FROM tokens_recuperacao
        WHERE usuario_id = :usuarioId
        AND codigo = :codigo
        AND utilizado = 0
        LIMIT 1
    """)
    suspend fun buscarToken(
        usuarioId: String,
        codigo: String
    ): TokenRecuperacaoEntity?

    @Query("""
        UPDATE tokens_recuperacao
        SET utilizado = 1
        WHERE id = :tokenId
    """)
    suspend fun marcarComoUtilizado(tokenId: String)

    @Query("""
        DELETE FROM tokens_recuperacao
        WHERE expira_em < :agora
    """)
    suspend fun excluirTokensExpirados(agora: Long)
}
