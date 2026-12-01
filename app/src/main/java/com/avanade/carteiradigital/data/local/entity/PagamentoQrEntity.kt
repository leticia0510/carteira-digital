package com.avanade.carteiradigital.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "pagamentos_qr",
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
data class PagamentoQrEntity(
    @PrimaryKey
    val id: String,

    val transacao_id: String,
    val payload_qr: String,
    val recebedor: String,
    val vencimento: Long
)
