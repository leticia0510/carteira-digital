package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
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

    @ColumnInfo(name = "conta_id")
    val contaId: Long,

    @ColumnInfo(name = "categoria_id")
    val categoriaId: String,

    val tipo: String,
    val valor: Double,
    val descricao: String,

    @ColumnInfo(name = "data_hora")
    val dataHora: Long
)
