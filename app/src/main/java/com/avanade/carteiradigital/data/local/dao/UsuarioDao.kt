
package com.avanade.carteiradigital.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.avanade.carteiradigital.data.local.entity.UsuarioEntity

@Dao
interface UsuarioDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun criarUsuario(usuario: UsuarioEntity): Long

    @Query("""
        SELECT * FROM usuarios
        WHERE email = :email
        LIMIT 1
    """)
    suspend fun buscarUsuarioPorEmail(email: String): UsuarioEntity?

    @Query("""
        SELECT * FROM usuarios
        WHERE id = :id
        LIMIT 1
    """)
    suspend fun getUsuarioPorId(id: Long): UsuarioEntity?

    @Query("""
        SELECT * FROM usuarios
        WHERE email = :email AND senha_hash = :senha
    """)
    suspend fun login(
        email: String,
        senha: String
    ): UsuarioEntity?

    @Query("""
        UPDATE usuarios
        SET onboarding_concluido = 1
        WHERE id = :usuarioId
    """)
    suspend fun concluirOnboarding(usuarioId: Long)
}
