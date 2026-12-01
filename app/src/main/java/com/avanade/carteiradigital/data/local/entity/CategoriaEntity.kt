package com.avanade.carteiradigital.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categorias")
data class CategoriaEntity(
    @PrimaryKey
    val id: String,

    val nome: String,
    val icone: String,
    val cor: String
)
