package com.avanade.carteiradigital.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.data.local.UserSession
import com.avanade.carteiradigital.domain.repository.TransacaoRepository
import com.avanade.carteiradigital.presentation.intent.ExtratoEffect
import com.avanade.carteiradigital.presentation.intent.ExtratoIntent
import com.avanade.carteiradigital.presentation.uistate.ExtratoTransacaoUiState
import com.avanade.carteiradigital.presentation.uistate.ExtratoUiState
import com.avanade.carteiradigital.presentation.uistate.FiltroExtrato
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale
import kotlin.coroutines.cancellation.CancellationException

class ExtratoViewModel(
    private val transacaoRepository: TransacaoRepository,
    private val userSession: UserSession
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExtratoUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<ExtratoEffect>()
    val effect = _effect.receiveAsFlow()

    val transacoesFiltradas: StateFlow<List<ExtratoTransacaoUiState>> =
        uiState
            .map { estado ->

                estado.transacoes.filter { transacao ->

                    val correspondePesquisa =
                        transacao.descricao.contains(
                            estado.pesquisa,
                            ignoreCase = true
                        ) ||
                                transacao.nome.contains(
                                    estado.pesquisa,
                                    ignoreCase = true
                                )

                    val correspondeTipo = when (estado.filtroSelecionado) {

                        FiltroExtrato.TODOS -> true

                        FiltroExtrato.ENTRADAS ->
                            transacao.tipo.equals("ENTRADA", ignoreCase = true)

                        FiltroExtrato.SAIDAS ->
                            transacao.tipo.equals("SAIDA", ignoreCase = true) ||
                                    transacao.tipo.equals("SAÍDA", ignoreCase = true)
                    }

                    correspondePesquisa && correspondeTipo
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun onIntent(intent: ExtratoIntent) {

        when (intent) {

            ExtratoIntent.CarregarExtrato -> carregarExtrato()

            is ExtratoIntent.PesquisarTransacoes -> {
                _uiState.update {
                    it.copy(pesquisa = intent.pesquisa)
                }
            }

            is ExtratoIntent.SelecionarFiltro -> {
                _uiState.update {
                    it.copy(filtroSelecionado = intent.filtro)
                }
            }

            ExtratoIntent.AbrirConfiguracoes -> {
                enviarEffect(
                    ExtratoEffect.NavigateToConfiguracoes
                )
            }

            ExtratoIntent.ErrorShown -> {
                _uiState.update {
                    it.copy(erro = null)
                }
            }
        }
    }

    private fun carregarExtrato() {

        viewModelScope.launch {

            try {

                _uiState.update {
                    it.copy(
                        isLoading = true,
                        erro = null
                    )
                }

                val contaId = userSession.buscarUsuarioId()
                    ?: throw IllegalStateException(
                        "Conta não encontrada na sessão"
                    )

                val resultado = transacaoRepository.listarTransacoes(
                    contaId = contaId
                )

                val transacoes = resultado.map { transacao ->

                    val formatterData = DateTimeFormatter.ofPattern("dd/MM/yyyy")

                    val formatterHora = DateTimeFormatter.ofPattern("HH:mm")

                    val dataHora = Instant.ofEpochMilli(transacao.dataHora)
                        .atZone(ZoneId.systemDefault())

                    val dataFormatada = dataHora.format(formatterData)
                    val horaFormatada = dataHora.format(formatterHora)

                    ExtratoTransacaoUiState(
                        id = transacao.id,
                        imagem = R.drawable.transacao,
                        descricao = transacao.descricao,
                        nome = transacao.categoriaNome,
                        data = dataFormatada,
                        hora = horaFormatada,
                        valor = transacao.valor / 100.0,
                        tipo = transacao.tipo
                    )
                }

                _uiState.update {
                    it.copy(
                        transacoes = transacoes,
                        isLoading = false,
                        erro = null
                    )
                }

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        erro = "Não foi possível carregar o extrato."
                    )
                }
            }
        }
    }
    private fun enviarEffect(effect: ExtratoEffect) {

        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}
