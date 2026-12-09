
package com.avanade.carteiradigital.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "favoritos",
    foreignKeys = [
        ForeignKey(
            entity = ContaEntity::class,
            parentColumns = ["id"],
            childColumns = ["conta_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("conta_id")]
)
data class FavoritoEntity(
    @PrimaryKey
    val id: String,

    @ColumnInfo(name = "conta_id")
    val contaId: Long,

    val nome: String,
    val banco: String,

    @ColumnInfo(name = "chave_pix")
    val chavePix: String,

    val apelido: String
)
