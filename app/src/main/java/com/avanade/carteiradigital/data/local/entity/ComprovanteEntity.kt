package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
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

    @ColumnInfo(name = "transacao_id")
    val transacaoId: String,

    @ColumnInfo(name = "codigo_autenticacao")
    val codigoAutenticacao: String,

    @ColumnInfo(name = "emitido_em")
    val emitidoEm: Long,

    @ColumnInfo(name = "url_pdf")
    val urlPdf: String
)
