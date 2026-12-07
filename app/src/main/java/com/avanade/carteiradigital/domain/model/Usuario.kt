package com.avanade.carteiradigital.domain.model

data class Usuario(
    val id: Long = 0L,
    val nome: String,
    val email: String,
    val senhaHash: String,
    val onboardingConcluido: Boolean = false
)
