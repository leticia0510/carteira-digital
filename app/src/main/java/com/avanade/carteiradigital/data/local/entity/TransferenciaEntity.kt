package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "transferencias",
    foreignKeys = [
        ForeignKey(
            entity = TransacaoEntity::class,
            parentColumns = ["id"],
            childColumns = ["transacao_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = FavoritoEntity::class,
            parentColumns = ["id"],
            childColumns = ["favorecido_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["transacao_id"], unique = true),
        Index("favorecido_id")
    ]
)
data class TransferenciaEntity(
    @PrimaryKey
    val id: String,

    @ColumnInfo(name = "transacao_id")
    val transacaoId: String,

    @ColumnInfo(name = "favorecido_id")
    val favorecidoId: String,

    val tipo: String,
    val status: String
)
