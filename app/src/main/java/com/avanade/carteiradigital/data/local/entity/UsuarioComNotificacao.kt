package com.avanade.carteiradigital.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation
import com.avanade.carteiradigital.data.local.entity.UsuarioEntity
import com.avanade.carteiradigital.data.local.entity.NotificacaoEntity

data class UsuarioComNotificacoes(

    @Embedded
    val usuario: UsuarioEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "usuario_id"
    )
    val notificacoes: List<NotificacaoEntity>
)
