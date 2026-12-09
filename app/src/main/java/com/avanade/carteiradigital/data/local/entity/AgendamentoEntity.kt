package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "agendamentos",
    foreignKeys = [
        ForeignKey(
            entity = ContaEntity::class,
            parentColumns = ["id"],
            childColumns = ["conta_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = FavoritoEntity::class,
            parentColumns = ["id"],
            childColumns = ["favorecido_id"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index("conta_id"),
        Index("favorecido_id")
    ]
)
data class AgendamentoEntity(
    @PrimaryKey
    val id: String,

    @ColumnInfo(name = "conta_id")
    val contaId: Long,

    @ColumnInfo(name = "favorecido_id")
    val favorecidoId: String?,

    val valor: Long,

    @ColumnInfo(name = "data_execucao")
    val dataExecucao: Long,

    val recorrencia: String?,
    val status: String
)
