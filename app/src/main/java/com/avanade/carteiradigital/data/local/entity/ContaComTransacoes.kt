package com.avanade.carteiradigital.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation
import com.avanade.carteiradigital.data.local.entity.ContaEntity
import com.avanade.carteiradigital.data.local.entity.TransacaoEntity

data class ContaComTransacoes(

    @Embedded
    val conta: ContaEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "conta_id"
    )
    val transacoes: List<TransacaoEntity>
)
