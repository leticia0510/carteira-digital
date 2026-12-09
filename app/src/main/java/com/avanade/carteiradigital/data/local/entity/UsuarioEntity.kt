
package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "usuarios"
)
data class UsuarioEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nome: String,
    val email: String,

    @ColumnInfo(name = "senha_hash")
    val senhaHash: String,


    @ColumnInfo(name = "onboarding_concluido")
    val onboardingConcluido: Boolean = false
)
