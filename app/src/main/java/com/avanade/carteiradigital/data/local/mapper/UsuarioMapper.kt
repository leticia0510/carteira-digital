package com.avanade.carteiradigital.data.local.mapper

import com.avanade.carteiradigital.data.local.entity.UsuarioEntity
import com.avanade.carteiradigital.domain.model.Usuario

fun UsuarioEntity.toDomain(): Usuario {
    return Usuario(
        id = id,
        nome = nome,
        email = email,
        senhaHash = senhaHash,
        onboardingConcluido = onboardingConcluido
    )
}

fun Usuario.toEntity(): UsuarioEntity {
    return UsuarioEntity(
        id = id,
        nome = nome,
        email = email,
        senhaHash = senhaHash,
        onboardingConcluido = onboardingConcluido
    )
}
