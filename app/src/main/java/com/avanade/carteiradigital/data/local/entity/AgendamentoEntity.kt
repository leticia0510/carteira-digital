package com.avanade.carteiradigital.data.local.entity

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

    val conta_id: String,
    val favorecido_id: String?,

    val valor: Long,
    val data_execucao: Long,
    val recorrencia: String?,
    val status: String
)
