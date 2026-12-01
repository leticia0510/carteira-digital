package com.avanade.carteiradigital.data.local.mapper

import com.avanade.carteiradigital.data.local.entity.UsuarioEntity
import com.avanade.carteiradigital.domain.model.Usuario

fun UsuarioEntity.toDomain(): Usuario {
    return Usuario(
        id = id,
        nome = nome,
        email = email,
        senhaHash = senha_hash,
        onboardingConcluido = onboarding_concluido
    )
}

fun Usuario.toEntity(): UsuarioEntity {
    return UsuarioEntity(
        id = id,
        nome = nome,
        email = email,
        senha_hash = senhaHash,
        onboarding_concluido = onboardingConcluido
    )
}
