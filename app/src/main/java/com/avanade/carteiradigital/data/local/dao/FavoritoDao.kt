package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.FavoritoEntity

@Dao
interface FavoritoDao {

    @Insert
    suspend fun adicionarFavorito(favorito: FavoritoEntity)

    @Query("""
        SELECT * FROM favoritos
        WHERE conta_id = :contaId
        ORDER BY nome ASC
    """)
    suspend fun listarFavoritos(contaId: String): List<FavoritoEntity>

    @Query("""
        SELECT * FROM favoritos
        WHERE id = :id
        LIMIT 1
    """)
    suspend fun buscarFavorito(id: String): FavoritoEntity?

    @Delete
    suspend fun removerFavorito(favorito: FavoritoEntity)
}
