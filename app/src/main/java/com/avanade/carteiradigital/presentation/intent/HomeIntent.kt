
package com.avanade.carteiradigital.presentation.intent

sealed interface HomeIntent {

    data object CarregarHome : HomeIntent
    data object AlternarVisibilidadeSaldo : HomeIntent
    data object PixClicked : HomeIntent
    data object TransferirClicked : HomeIntent
    data object PagarClicked : HomeIntent
    data object QrCodeClicked : HomeIntent
    data object VerTodasTransacoesClicked : HomeIntent
    data object ErrorShown : HomeIntent
}
