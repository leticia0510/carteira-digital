package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.ConfiguracaoEntity

@Dao
interface ConfiguracaoDao {

    @Insert
    suspend fun criarConfiguracao(configuracao: ConfiguracaoEntity)

    @Query("""
        SELECT * FROM configuracoes
        WHERE usuario_id = :usuarioId
        LIMIT 1
    """)
    suspend fun buscarConfiguracao(usuarioId: String): ConfiguracaoEntity?

    @Update
    suspend fun atualizarConfiguracao(configuracao: ConfiguracaoEntity)
}
