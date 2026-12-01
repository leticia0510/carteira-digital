package com.avanade.carteiradigital.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "configuracoes",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["id"],
            childColumns = ["usuario_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["usuario_id"], unique = true)
    ]
)
data class ConfiguracaoEntity(
    @PrimaryKey
    val id: String,

    val usuario_id: String,
    val biometria_ativa: Boolean = false,
    val notificacoes_ativas: Boolean = true,
    val idioma: String = "pt-BR",
    val tema: String = "claro"
)
