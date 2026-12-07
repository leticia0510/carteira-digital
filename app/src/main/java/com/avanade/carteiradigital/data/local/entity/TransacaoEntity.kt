package com.avanade.carteiradigital.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "transacoes",
    foreignKeys = [
        ForeignKey(
            entity = ContaEntity::class,
            parentColumns = ["id"],
            childColumns = ["conta_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CategoriaEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoria_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index("conta_id"),
        Index("categoria_id")
    ]
)
data class TransacaoEntity(
    @PrimaryKey
    val id: String,

    val conta_id: String,
    val categoria_id: String,

    val tipo: String,
    val valor: Double,
    val descricao: String,
    val data_hora: Long
)
