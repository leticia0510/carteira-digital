package com.avanade.carteiradigital.presentation.intent

sealed interface HomeEffect {

    data object NavigateToPix : HomeEffect
    data object NavigateToTransferir : HomeEffect
    data object NavigateToPagar : HomeEffect
    data object NavigateToQrCode : HomeEffect
    data object NavigateToTransacoes : HomeEffect
}
