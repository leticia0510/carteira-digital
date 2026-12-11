package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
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

    @ColumnInfo(name = "usuario_id")
    val usuarioId: String,

    @ColumnInfo(name = "biometria_ativa")
    val biometriaAtiva: Boolean = false,

    @ColumnInfo(name = "notificacoes_ativas")
    val notificacoesAtivas: Boolean = true,

    val idioma: String = "pt-BR",
    val tema: String = "claro"
)
