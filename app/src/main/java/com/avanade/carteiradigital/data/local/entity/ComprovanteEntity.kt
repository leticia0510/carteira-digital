package com.avanade.carteiradigital.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "comprovantes",
    foreignKeys = [
        ForeignKey(
            entity = TransacaoEntity::class,
            parentColumns = ["id"],
            childColumns = ["transacao_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["transacao_id"], unique = true)
    ]
)
data class ComprovanteEntity(
    @PrimaryKey
    val id: String,

    val transacao_id: String,
    val codigo_autenticacao: String,
    val emitido_em: Long,
    val url_pdf: String
)
