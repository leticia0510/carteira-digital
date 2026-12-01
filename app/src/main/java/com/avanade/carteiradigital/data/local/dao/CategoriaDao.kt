package com.avanade.carteiradigital.data.local.dao

import androidx.room.*
import com.avanade.carteiradigital.data.local.entity.CategoriaEntity

@Dao
interface CategoriaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun salvarCategoria(categoria: CategoriaEntity)

    @Query("SELECT * FROM categorias ORDER BY nome ASC")
    suspend fun listarCategorias(): List<CategoriaEntity>

    @Query("""
        SELECT * FROM categorias
        WHERE id = :id
        LIMIT 1
    """)
    suspend fun buscarCategoria(id: String): CategoriaEntity?
}
