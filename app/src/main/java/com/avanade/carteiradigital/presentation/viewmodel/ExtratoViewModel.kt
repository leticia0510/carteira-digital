package com.avanade.carteiradigital.presentation.viewmodel

import ExtratoUiState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.data.local.UserSession
import com.avanade.carteiradigital.domain.model.TipoTransacao
import com.avanade.carteiradigital.domain.repository.ContaRepository
import com.avanade.carteiradigital.domain.repository.TransacaoRepository
import com.avanade.carteiradigital.presentation.intent.ExtratoEffect
import com.avanade.carteiradigital.presentation.intent.ExtratoIntent
import com.avanade.carteiradigital.presentation.uistate.CardTransacaoUiState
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
    private val contaRepository: ContaRepository,
    private val userSession: UserSession
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExtratoUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<ExtratoEffect>()
    val effect = _effect.receiveAsFlow()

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

                val usuarioId = userSession.buscarUsuarioId()
                    ?: throw IllegalStateException(
                        "Usuário não encontrado na sessão"
                    )

                val conta = contaRepository.buscarContaPorUsuario(
                    usuarioId
                ) ?: throw IllegalStateException(
                    "Conta não encontrada"
                )

                val contaId = conta.id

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

                    CardTransacaoUiState(
                        id = transacao.id,
                        imagem = R.drawable.transacao,
                        descricao = transacao.descricao,
                        nome = transacao.categoriaNome,
                        data = dataFormatada,
                        hora = horaFormatada,
                        valor = transacao.valor,
                        tipo = when (transacao.tipo.uppercase()) {
                            "ENTRADA" -> TipoTransacao.ENTRADA
                            "SAIDA", "SAÍDA" -> TipoTransacao.SAIDA
                            else -> throw IllegalArgumentException(
                                "Tipo de transação inválido: ${transacao.tipo}"
                            )
                        }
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
