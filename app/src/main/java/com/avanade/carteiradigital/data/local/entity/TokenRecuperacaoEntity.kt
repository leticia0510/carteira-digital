package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "tokens_recuperacao",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["id"],
            childColumns = ["usuario_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("usuario_id")]
)
data class TokenRecuperacaoEntity(
    @PrimaryKey
    val id: String,

    @ColumnInfo(name = "usuario_id")
    val usuarioId: Long,

    val codigo: String,

    @ColumnInfo(name = "expira_em")
    val expiraEm: Long,

    val utilizado: Boolean = false
)
