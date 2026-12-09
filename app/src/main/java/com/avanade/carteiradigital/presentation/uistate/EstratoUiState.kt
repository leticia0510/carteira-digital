
package com.avanade.carteiradigital.presentation.uistate

data class ExtratoUiState(
    val transacoes: List<ExtratoTransacaoUiState> = emptyList(),
    val transacoesFiltradas: List<ExtratoTransacaoUiState> = emptyList(),
    val pesquisa: String = "",
    val filtroSelecionado: FiltroExtrato = FiltroExtrato.TODOS,
    val isLoading: Boolean = false,
    val erro: String? = null
)

data class ExtratoTransacaoUiState(
    val id: String,
    val imagem: Int,
    val descricao: String,
    val nome: String,
    val data: String,
    val hora: String,
    val valor: Double,
    val tipo: String
)

enum class FiltroExtrato {
    TODOS,
    ENTRADAS,
    SAIDAS
}
