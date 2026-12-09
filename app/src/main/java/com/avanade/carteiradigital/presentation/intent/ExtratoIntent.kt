package com.avanade.carteiradigital.presentation.intent

import com.avanade.carteiradigital.presentation.uistate.FiltroExtrato

sealed interface ExtratoIntent {

    data object CarregarExtrato : ExtratoIntent

    data class PesquisarTransacoes(
        val pesquisa: String
    ) : ExtratoIntent

    data class SelecionarFiltro(
        val filtro: FiltroExtrato
    ) : ExtratoIntent

    data object AbrirConfiguracoes : ExtratoIntent

    data object ErrorShown : ExtratoIntent
}
