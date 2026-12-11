
package com.avanade.carteiradigital.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.data.local.UserSession
import com.avanade.carteiradigital.domain.model.TipoTransacao
import com.avanade.carteiradigital.domain.usecase.CarregarHomeUseCase
import com.avanade.carteiradigital.presentation.intent.HomeEffect
import com.avanade.carteiradigital.presentation.intent.HomeIntent
import com.avanade.carteiradigital.presentation.uistate.CardTransacaoUiState
import com.avanade.carteiradigital.presentation.uistate.HomeTransacaoUiState
import com.avanade.carteiradigital.presentation.uistate.HomeUiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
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

class HomeViewModel(
    private val carregarHomeUseCase: CarregarHomeUseCase,
    private val userSession: UserSession
) : ViewModel() {

    companion object {
        private const val TAG = "HOME_DEBUG"
    }

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<HomeEffect>()
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: HomeIntent) {
        Log.d(TAG, "Intent recebido: $intent")

        when (intent) {

            HomeIntent.CarregarHome -> carregarHome()

            HomeIntent.AlternarVisibilidadeSaldo -> {
                _uiState.update {
                    it.copy(
                        saldoVisivel = !it.saldoVisivel
                    )
                }
            }

            HomeIntent.PixClicked ->
                enviarEffect(HomeEffect.NavigateToPix)

            HomeIntent.TransferirClicked ->
                enviarEffect(HomeEffect.NavigateToTransferir)

            HomeIntent.PagarClicked ->
                enviarEffect(HomeEffect.NavigateToPagar)

            HomeIntent.QrCodeClicked ->
                enviarEffect(HomeEffect.NavigateToQrCode)

            HomeIntent.VerTodasTransacoesClicked ->
                enviarEffect(HomeEffect.NavigateToTransacoes)

            HomeIntent.ErrorShown -> {
                _uiState.update {
                    it.copy(erro = null)
                }
            }
        }
    }

    private fun carregarHome() {
        viewModelScope.launch {
            try {
                Log.d(TAG, "========== INICIANDO HOME ==========")

                _uiState.update {
                    it.copy(
                        isLoading = true,
                        erro = null
                    )
                }

                // 1. Verifica o ID salvo na sessão
                val usuarioId = userSession.buscarUsuarioId()

                Log.d(TAG, "ID do usuário na sessão: $usuarioId")

                if (usuarioId == null) {
                    Log.e(TAG, "ERRO: ID do usuário não encontrado na sessão!")
                    throw IllegalStateException("Sessão não encontrada")
                }

                // 2. Executa o UseCase
                Log.d(TAG, "Chamando CarregarHomeUseCase para ID: $usuarioId")

                val resultado = carregarHomeUseCase(
                    usuarioId = usuarioId
                )

                // 3. Verifica o retorno do UseCase
                Log.d(TAG, "Resultado completo: $resultado")
                Log.d(TAG, "Nome retornado pelo UseCase: '${resultado.nomeUsuario}'")
                Log.d(TAG, "Nome está vazio: ${resultado.nomeUsuario.isBlank()}")
                Log.d(TAG, "Saldo retornado: ${resultado.saldo}")
                Log.d(TAG, "Quantidade de transações: ${resultado.transacoes.size}")

                if (resultado.nomeUsuario.isBlank()) {
                    Log.e(TAG, "ATENÇÃO: O UseCase retornou o nome do usuário vazio!")
                }

                // 4. Mapeia as transações
                val transacoes = resultado.transacoes.map { transacao ->

                    Log.d(TAG, "Mapeando transação: ${transacao.descricao}")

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
                        valor = transacao.valor / 100.0,
                        tipo = when (transacao.tipo.uppercase()) {
                            "ENTRADA" -> TipoTransacao.ENTRADA
                            "SAIDA", "SAÍDA" -> TipoTransacao.SAIDA
                            else -> throw IllegalArgumentException(
                                "Tipo de transação inválido: ${transacao.tipo}"
                            )
                        }
                    )
                }

                // 5. Atualiza o estado da tela
                Log.d(TAG, "Atualizando HomeUiState com nome: '${resultado.nomeUsuario}'")

                _uiState.update {
                    it.copy(
                        nomeUsuario = resultado.nomeUsuario,
                        saldo = resultado.saldo.toDouble(),
                        transacoes = transacoes,
                        isLoading = false,
                        erro = null
                    )
                }

                // 6. Confirma o estado atualizado
                Log.d(TAG, "Nome no estado atualizado: '${_uiState.value.nomeUsuario}'")
                Log.d(TAG, "Estado completo: ${_uiState.value}")

                Log.d(TAG, "========== HOME CARREGADA ==========")

            } catch (e: CancellationException) {
                Log.w(TAG, "Carregamento da Home cancelado")
                throw e

            } catch (e: Exception) {
                Log.e(TAG, "ERRO AO CARREGAR HOME: ${e.message}", e)

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        erro = "Não foi possível carregar os dados da conta."
                    )
                }
            }
        }
    }

    private fun enviarEffect(effect: HomeEffect) {
        Log.d(TAG, "Enviando efeito: $effect")

        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}
