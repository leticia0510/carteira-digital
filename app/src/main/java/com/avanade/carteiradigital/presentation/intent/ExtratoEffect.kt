package com.avanade.carteiradigital.presentation.intent

sealed interface ExtratoEffect {

    data object NavigateToConfiguracoes : ExtratoEffect
}
