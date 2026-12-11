import com.avanade.carteiradigital.domain.model.FiltroExtrato
import com.avanade.carteiradigital.domain.model.TipoTransacao
import com.avanade.carteiradigital.presentation.uistate.CardTransacaoUiState

data class ExtratoUiState(
    val transacoes: List<CardTransacaoUiState> = emptyList(),
    val pesquisa: String = "",
    val filtroSelecionado: FiltroExtrato = FiltroExtrato.TODOS,
    val isLoading: Boolean = false,
    val erro: String? = null
) {
    val transacoesFiltradas: List<CardTransacaoUiState>
        get() = transacoes.filter { transacao ->

            val correspondePesquisa =
                transacao.descricao.contains(
                    pesquisa,
                    ignoreCase = true
                ) ||
                        transacao.nome.contains(
                            pesquisa,
                            ignoreCase = true
                        )

            val correspondeTipo = when (filtroSelecionado) {

                FiltroExtrato.TODOS -> true

                FiltroExtrato.ENTRADAS ->
                    transacao.tipo == TipoTransacao.ENTRADA

                FiltroExtrato.SAIDAS ->
                    transacao.tipo == TipoTransacao.SAIDA
            }

            correspondePesquisa && correspondeTipo
        }
}

