package com.avanade.carteiradigital.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.avanade.carteiradigital.R
import com.avanade.carteiradigital.data.local.UserSession
import com.avanade.carteiradigital.domain.usecase.CarregarHomeUseCase
import com.avanade.carteiradigital.presentation.intent.HomeEffect
import com.avanade.carteiradigital.presentation.intent.HomeIntent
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
import java.util.Date
import java.util.Locale
import kotlin.coroutines.cancellation.CancellationException

class HomeViewModel(
    private val carregarHomeUseCase: CarregarHomeUseCase,
    private val userSession: UserSession
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<HomeEffect>()
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: HomeIntent) {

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
                _uiState.update {
                    it.copy(
                        isLoading = true,
                        erro = null
                    )
                }

                val usuarioId = userSession.buscarUsuarioId()
                    ?: throw IllegalStateException(
                        "Sessão não encontrada"
                    )

                val resultado = carregarHomeUseCase(
                    usuarioId = usuarioId
                )

                val transacoes = resultado.transacoes.map { transacao ->

                    val data = Date(transacao.dataHora)

                    val dataFormatada = SimpleDateFormat(
                        "dd/MM/yyyy",
                        Locale("pt", "BR")
                    ).format(data)

                    val horaFormatada = SimpleDateFormat(
                        "HH:mm",
                        Locale("pt", "BR")
                    ).format(data)

                    HomeTransacaoUiState(
                        image = R.drawable.transacao,
                        description = transacao.descricao,
                        name = transacao.categoriaNome,
                        date = dataFormatada,
                        hour = horaFormatada,
                        value = NumberFormat.getCurrencyInstance(
                            Locale("pt", "BR")
                        ).format(transacao.valor / 100.0)
                    )
                }

                _uiState.update {
                    it.copy(
                        nomeUsuario = resultado.nomeUsuario,
                        saldo = resultado.saldo.toDouble(),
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
                        erro = "Não foi possível carregar os dados da conta."
                    )
                }
            }
        }
    }

    private fun enviarEffect(effect: HomeEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}
