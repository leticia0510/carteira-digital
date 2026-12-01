
package com.avanade.carteiradigital.data.local.entity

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

    val conta_id: String,
    val nome: String,
    val banco: String,
    val chave_pix: String,
    val apelido: String
)
