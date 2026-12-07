package com.avanade.carteiradigital.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "contas",
    foreignKeys = [
        ForeignKey(
            entity = UsuarioEntity::class,
            parentColumns = ["id"],
            childColumns = ["usuarioId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["usuarioId"], unique = true)
    ]
)
data class ContaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    val usuarioId: Long,
    val agencia: String,
    val numero: String = "",
    val saldo: Long = 0L,
    val status: String = "ATIVA"
)
